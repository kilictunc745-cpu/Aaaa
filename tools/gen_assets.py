#!/usr/bin/env python3
"""
Tnc Animals - asset uretici.

Tum mob modelleri (Java), dokulari (PNG), item dokulari, lang, loot, tarif ve
biome spawn JSON dosyalari buradan uretilir. Renkleri/boyutlari degistirip
tekrar calistirabilirsin:

    pip install pillow
    python3 tools/gen_assets.py

Hepsi orijinal tasarimdir; baska bir modun dosyalarindan kopya yoktur.
"""
import json
import os
import random
import sys

from PIL import Image, ImageDraw

ROOT = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
MOD = "tncanimals"
JAVA_DIR = os.path.join(ROOT, "src/main/java/com/tnc/animals/client")
RES = os.path.join(ROOT, "src/main/resources")
ASSETS = os.path.join(RES, "assets", MOD)
DATA = os.path.join(RES, "data", MOD)


def w(path, text):
    os.makedirs(os.path.dirname(path), exist_ok=True)
    with open(path, "w", encoding="utf-8") as f:
        f.write(text)


def wj(path, obj):
    w(path, json.dumps(obj, indent=2, ensure_ascii=False) + "\n")


# --------------------------------------------------------------------------
# Mob model tanimlari
# P(...): size=(w,h,d) kutu boyutu, off=(x,y,z) kutu ofseti, pivot=(x,y,z) parca
# merkezi (parent'a gore), rot=(x,y,z) radyan.
# Model uzayinda y=24 zemin, yukari = eksi y, on = eksi z.
# Animasyon icin ozel isimler: head, body, leg0..leg3, cleg0..cleg5 (yengec),
# tail, wing_l/wing_r, flipper_l/flipper_r, claw_l/claw_r
# --------------------------------------------------------------------------
def P(name, size, off, pivot, parent=None, rot=(0, 0, 0), col=(128, 128, 128), **paint):
    d = dict(name=name, size=size, off=off, pivot=pivot, parent=parent, rot=rot, col=col)
    d.update(paint)
    return d


WHITE = (242, 245, 250)

MOBS = {}

MOBS["crab"] = [
    P("body", (10, 4, 8), (-5, -3, -4), (0, 21, 0), col=(200, 70, 45), top=(214, 84, 52),
      under=(232, 181, 138), spots=((225, 120, 80), 0.06),
      px=[("front", 4, 2, (110, 28, 20)), ("front", 5, 2, (110, 28, 20))]),
    P("eye_r", (1, 2, 1), (0, -2, 0), (-3, 18, -3), col=(20, 20, 24), top=(250, 250, 250)),
    P("eye_l", (1, 2, 1), (0, -2, 0), (2, 18, -3), col=(20, 20, 24), top=(250, 250, 250)),
    P("claw_r", (3, 3, 5), (-3, -1, -5), (-4, 20, -3), col=(180, 48, 30), fills={"front": ((228, 110, 78), 0)}),
    P("claw_l", (3, 3, 5), (0, -1, -5), (4, 20, -3), col=(180, 48, 30), fills={"front": ((228, 110, 78), 0)}),
    P("cleg0", (4, 1, 1), (-4, 0, 0), (-5, 21, -3), rot=(0, 0, -0.5), col=(170, 50, 32)),
    P("cleg1", (4, 1, 1), (-4, 0, 0), (-5, 21, 0), rot=(0, 0, -0.5), col=(170, 50, 32)),
    P("cleg2", (4, 1, 1), (-4, 0, 0), (-5, 21, 3), rot=(0, 0, -0.5), col=(170, 50, 32)),
    P("cleg3", (4, 1, 1), (0, 0, 0), (5, 21, -3), rot=(0, 0, 0.5), col=(170, 50, 32)),
    P("cleg4", (4, 1, 1), (0, 0, 0), (5, 21, 0), rot=(0, 0, 0.5), col=(170, 50, 32)),
    P("cleg5", (4, 1, 1), (0, 0, 0), (5, 21, 3), rot=(0, 0, 0.5), col=(170, 50, 32)),
]

MOBS["penguin"] = [
    P("body", (8, 9, 6), (-4, -9, -3), (0, 21, 0), col=(31, 36, 48),
      fills={"front": ((238, 240, 244), 1), "under": ((238, 240, 244), 0)}),
    P("head", (6, 5, 6), (-3, -5, -3), (0, 12, 0), col=(31, 36, 48),
      px=[("front", 1, 2, (250, 250, 250)), ("front", 4, 2, (250, 250, 250)),
          ("front", 1, 3, (10, 10, 14)), ("front", 4, 3, (10, 10, 14)),
          ("front", 2, 4, (255, 200, 60)), ("front", 3, 4, (255, 200, 60))]),
    P("beak", (2, 1, 2), (-1, 0, -2), (0, -2, -3), parent="head", col=(245, 160, 40)),
    P("leg0", (2, 3, 3), (-1, 0, -2), (-2, 21, 0), col=(245, 160, 40)),
    P("leg1", (2, 3, 3), (-1, 0, -2), (2, 21, 0), col=(245, 160, 40)),
    P("flipper_r", (1, 6, 4), (-1, 0, -2), (-4, 13, 0), col=(24, 28, 38)),
    P("flipper_l", (1, 6, 4), (0, 0, -2), (4, 13, 0), col=(24, 28, 38)),
]

MOBS["capybara"] = [
    P("body", (8, 8, 14), (-4, -4, -7), (0, 16, 0), col=(139, 107, 74), top=(150, 116, 80),
      under=(169, 135, 96), spots=((120, 92, 64), 0.08)),
    P("head", (6, 6, 6), (-3, -3, -6), (0, 15, -7), col=(139, 107, 74),
      px=[("front", 1, 2, (20, 16, 14)), ("front", 4, 2, (20, 16, 14))]),
    P("snout", (4, 3, 3), (-2, -1, -3), (0, 1, -6), parent="head", col=(120, 92, 64),
      fills={"front": ((60, 42, 34), 1)}),
    P("ear_r", (1, 2, 1), (-1, -2, 0), (-2, -3, -1), parent="head", col=(110, 84, 58)),
    P("ear_l", (1, 2, 1), (0, -2, 0), (2, -3, -1), parent="head", col=(110, 84, 58)),
    P("leg0", (3, 4, 3), (-1, 0, -1), (-3, 20, -5), col=(112, 86, 60)),
    P("leg1", (3, 4, 3), (-2, 0, -1), (3, 20, -5), col=(112, 86, 60)),
    P("leg2", (3, 4, 3), (-1, 0, -1), (-3, 20, 5), col=(112, 86, 60)),
    P("leg3", (3, 4, 3), (-2, 0, -1), (3, 20, 5), col=(112, 86, 60)),
]

MOBS["raccoon"] = [
    P("body", (6, 6, 10), (-3, -3, -5), (0, 18, 0), col=(120, 120, 128), top=(100, 100, 108),
      under=(190, 190, 196), spots=((90, 90, 98), 0.08)),
    P("head", (6, 5, 5), (-3, -3, -5), (0, 16, -5), col=(140, 140, 148),
      px=[("front", x, 2, (35, 35, 40)) for x in range(6)] +
         [("front", 1, 2, (250, 250, 250)), ("front", 4, 2, (250, 250, 250)),
          ("front", 2, 4, (230, 228, 222)), ("front", 3, 4, (230, 228, 222))]),
    P("snout", (2, 2, 3), (-1, -1, -3), (0, 1, -5), parent="head", col=(235, 232, 226),
      fills={"front": ((25, 25, 28), 0)}),
    P("ear_r", (2, 2, 1), (0, -1, 0), (-3, -3, -3), parent="head", col=(70, 70, 76)),
    P("ear_l", (2, 2, 1), (0, -1, 0), (1, -3, -3), parent="head", col=(70, 70, 76)),
    P("leg0", (2, 4, 2), (-1, 0, -1), (-2, 20, -3), col=(40, 40, 44)),
    P("leg1", (2, 4, 2), (-1, 0, -1), (2, 20, -3), col=(40, 40, 44)),
    P("leg2", (2, 4, 2), (-1, 0, -1), (-2, 20, 4), col=(40, 40, 44)),
    P("leg3", (2, 4, 2), (-1, 0, -1), (2, 20, 4), col=(40, 40, 44)),
    P("tail", (4, 4, 8), (-2, -2, 0), (0, 17, 5), rot=(0.5, 0, 0), col=(120, 120, 128),
      bands=((30, 30, 34), 2)),
]

MOBS["bloom_cow"] = [
    P("body", (10, 10, 16), (-5, -5, -8), (0, 10, 0), col=(240, 236, 228), under=(255, 205, 205),
      patches=((176, 130, 92), 5)),
    P("head", (8, 8, 6), (-4, -4, -6), (0, 8, -8), col=(165, 118, 82),
      px=[("front", 1, 3, (20, 16, 14)), ("front", 6, 3, (20, 16, 14))]),
    P("muzzle", (6, 3, 1), (-3, -1, -1), (0, 2, -6), parent="head", col=(240, 170, 170),
      fills={"front": ((240, 170, 170), 0)},
      px=[("front", 1, 1, (120, 60, 60)), ("front", 4, 1, (120, 60, 60))]),
    P("horn_r", (1, 2, 1), (-1, -2, 0), (-4, -4, -3), parent="head", col=(245, 240, 215)),
    P("horn_l", (1, 2, 1), (0, -2, 0), (4, -4, -3), parent="head", col=(245, 240, 215)),
    P("leg0", (3, 9, 3), (-1, 0, -1), (-4, 15, -6), col=(165, 118, 82), patches=((240, 236, 228), 1)),
    P("leg1", (3, 9, 3), (-2, 0, -1), (4, 15, -6), col=(165, 118, 82), patches=((240, 236, 228), 1)),
    P("leg2", (3, 9, 3), (-1, 0, -1), (-4, 15, 6), col=(165, 118, 82), patches=((240, 236, 228), 1)),
    P("leg3", (3, 9, 3), (-2, 0, -1), (4, 15, 6), col=(165, 118, 82), patches=((240, 236, 228), 1)),
    P("bloom1", (3, 3, 3), (-1, -3, -1), (-2, 5, -3), col=(220, 50, 60), top=(255, 220, 60)),
    P("bloom2", (3, 3, 3), (-1, -3, -1), (2, 5, 2), col=(255, 214, 60), top=(240, 120, 30)),
    P("bloom3", (3, 3, 3), (-1, -3, -1), (-2, 5, 4), col=(90, 120, 230), top=(250, 250, 250)),
]

MOBS["glowmoth"] = [
    P("body", (4, 4, 8), (-2, -3, -4), (0, 16, 0), col=(190, 205, 110), top=(205, 220, 120),
      under=(230, 235, 170), bands=((160, 180, 90), 2)),
    P("head", (4, 4, 3), (-2, -2, -3), (0, 14, -4), col=(200, 215, 120),
      px=[("front", 0, 1, (30, 60, 40)), ("front", 3, 1, (30, 60, 40)),
          ("front", 0, 2, (30, 60, 40)), ("front", 3, 2, (30, 60, 40))]),
    P("ant_r", (1, 3, 1), (0, -3, 0), (-2, -2, -2), parent="head", col=(70, 90, 50)),
    P("ant_l", (1, 3, 1), (0, -3, 0), (1, -2, -2), parent="head", col=(70, 90, 50)),
    P("abdomen", (2, 3, 4), (-1, -1, 0), (0, 16, 4), col=(255, 245, 110), top=(255, 255, 170)),
    P("wing_r", (8, 1, 7), (-8, 0, -3), (-2, 13, 0), col=(160, 215, 200), top=(200, 245, 235)),
    P("wing_l", (8, 1, 7), (0, 0, -3), (2, 13, 0), col=(160, 215, 200), top=(200, 245, 235)),
]

MOBS["pebble_tortoise"] = [
    P("shell", (12, 5, 14), (-6, -4, -7), (0, 18, 0), col=(122, 118, 112), top=(134, 128, 120),
      under=(150, 140, 120), patches=((100, 96, 92), 6)),
    P("shell_top", (8, 3, 10), (-4, -3, -5), (0, 14, 0), col=(138, 132, 124), top=(110, 150, 84),
      patches=((160, 170, 110), 4)),
    P("head", (4, 4, 4), (-2, -2, -4), (0, 17, -7), col=(110, 125, 90),
      px=[("front", 0, 1, (20, 20, 20)), ("front", 3, 1, (20, 20, 20))]),
    P("leg0", (3, 5, 3), (-1, 0, -1), (-5, 19, -5), col=(105, 120, 88)),
    P("leg1", (3, 5, 3), (-2, 0, -1), (5, 19, -5), col=(105, 120, 88)),
    P("leg2", (3, 5, 3), (-1, 0, -1), (-5, 19, 5), col=(105, 120, 88)),
    P("leg3", (3, 5, 3), (-2, 0, -1), (5, 19, 5), col=(105, 120, 88)),
    P("tail", (2, 1, 2), (-1, -1, 0), (0, 19, 7), col=(100, 115, 85)),
]

MOBS["dune_mole"] = [
    P("body", (8, 7, 12), (-4, -4, -6), (0, 18, 0), col=(154, 123, 85), top=(140, 110, 76),
      under=(190, 162, 122), spots=((130, 100, 70), 0.08)),
    P("head", (6, 6, 5), (-3, -3, -5), (0, 17, -6), col=(160, 128, 90),
      px=[("front", 1, 2, (15, 12, 10)), ("front", 4, 2, (15, 12, 10))]),
    P("snout", (2, 2, 4), (-1, 0, -4), (0, 0, -5), parent="head", col=(217, 142, 142),
      fills={"front": ((190, 100, 110), 0)}),
    P("leg0", (4, 5, 3), (-2, 0, -2), (-5, 19, -4), col=(130, 100, 70), fills={"front": ((232, 220, 192), 0)}),
    P("leg1", (4, 5, 3), (-2, 0, -2), (5, 19, -4), col=(130, 100, 70), fills={"front": ((232, 220, 192), 0)}),
    P("leg2", (2, 4, 2), (-1, 0, -1), (-2, 20, 5), col=(130, 100, 70)),
    P("leg3", (2, 4, 2), (-1, 0, -1), (2, 20, 5), col=(130, 100, 70)),
    P("tail", (2, 1, 3), (-1, -1, 0), (0, 18, 6), col=(217, 142, 142)),
]

MOBS["magma_newt"] = [
    P("body", (6, 4, 14), (-3, -2, -7), (0, 20, 0), col=(45, 37, 35), top=(55, 45, 42),
      under=(90, 40, 25), cracks=((255, 106, 26), (255, 178, 46), 0.10)),
    P("head", (6, 4, 5), (-3, -2, -5), (0, 19, -7), col=(52, 42, 40),
      px=[("front", 1, 1, (255, 200, 50)), ("front", 4, 1, (255, 200, 50)),
          ("front", 1, 2, (255, 120, 30)), ("front", 4, 2, (255, 120, 30))],
      cracks=((255, 106, 26), (255, 178, 46), 0.05)),
    P("leg0", (2, 3, 2), (-1, 0, -1), (-3, 21, -5), col=(40, 32, 30), cracks=((255, 106, 26), (255, 178, 46), 0.08)),
    P("leg1", (2, 3, 2), (-1, 0, -1), (3, 21, -5), col=(40, 32, 30), cracks=((255, 106, 26), (255, 178, 46), 0.08)),
    P("leg2", (2, 3, 2), (-1, 0, -1), (-3, 21, 5), col=(40, 32, 30), cracks=((255, 106, 26), (255, 178, 46), 0.08)),
    P("leg3", (2, 3, 2), (-1, 0, -1), (3, 21, 5), col=(40, 32, 30), cracks=((255, 106, 26), (255, 178, 46), 0.08)),
    P("tail", (4, 2, 10), (-2, -1, 0), (0, 20, 7), col=(48, 40, 38),
      cracks=((255, 106, 26), (255, 178, 46), 0.12)),
]

MOBS["snow_hare"] = [
    P("body", (6, 6, 10), (-3, -3, -5), (0, 18, 1), col=WHITE, top=(235, 240, 246), under=(255, 255, 255)),
    P("head", (4, 4, 4), (-2, -2, -4), (0, 16, -4), col=WHITE,
      px=[("front", 0, 1, (40, 50, 110)), ("front", 3, 1, (40, 50, 110))]),
    P("nose", (2, 1, 1), (-1, 0, -1), (0, 1, -4), parent="head", col=(240, 160, 170)),
    P("ear_r", (1, 5, 1), (-1, -5, 0), (-1, -2, -2), parent="head", col=WHITE, top=(70, 75, 85)),
    P("ear_l", (1, 5, 1), (0, -5, 0), (1, -2, -2), parent="head", col=WHITE, top=(70, 75, 85)),
    P("leg0", (2, 4, 2), (-1, 0, -1), (-2, 20, -3), col=(235, 240, 246)),
    P("leg1", (2, 4, 2), (-1, 0, -1), (2, 20, -3), col=(235, 240, 246)),
    P("leg2", (2, 4, 4), (-1, 0, -2), (-3, 20, 4), col=(228, 234, 242)),
    P("leg3", (2, 4, 4), (-1, 0, -2), (3, 20, 4), col=(228, 234, 242)),
    P("tail", (2, 2, 2), (-1, -1, 0), (0, 17, 7), col=(255, 255, 255)),
]


# --------------------------------------------------------------------------
# UV paketleme + boyama
# --------------------------------------------------------------------------
def footprint(p):
    wd, ht, dp = p["size"]
    return 2 * (wd + dp), dp + ht


def pack(parts):
    for tw, th in [(64, 32), (64, 64), (128, 64), (128, 128)]:
        order = sorted(parts, key=lambda p: -footprint(p)[1])
        x = y = rowh = 0
        ok = True
        for p in order:
            fw, fh = footprint(p)
            if x + fw > tw:
                x = 0
                y += rowh
                rowh = 0
            if y + fh > th or fw > tw:
                ok = False
                break
            p["uv"] = (x, y)
            x += fw
            rowh = max(rowh, fh)
        if ok:
            return tw, th
    raise SystemExit("Texture atlas too small")


def clamp(v):
    return max(0, min(255, int(v)))


def regions(p):
    u, v = p["uv"]
    wd, ht, dp = p["size"]
    return {
        "right": (u, v + dp, dp, ht, "x"),
        "front": (u + dp, v + dp, wd, ht, None),
        "left": (u + dp + wd, v + dp, dp, ht, "x"),
        "back": (u + 2 * dp + wd, v + dp, wd, ht, None),
        "top": (u + dp, v, wd, dp, "y"),
        "under": (u + dp + wd, v, wd, dp, "y"),
    }


SHADE = {"top": 1.07, "under": 0.75, "front": 1.0, "back": 0.92, "left": 0.9, "right": 0.9}


def paint(img, p, rng):
    px = img.load()
    base = p["col"]
    fills = dict(p.get("fills", {}))
    if p.get("top"):
        fills.setdefault("top", (p["top"], 0))
    if p.get("under"):
        fills.setdefault("under", (p["under"], 0))
    regs = regions(p)
    for fname, (x0, y0, rw, rh, axis) in regs.items():
        for yy in range(rh):
            for xx in range(rw):
                c = base
                if fname in fills:
                    fc, inset = fills[fname]
                    if inset <= xx < rw - inset and inset <= yy < rh - inset:
                        c = fc
                n = 1 + rng.uniform(-0.05, 0.05)
                s = SHADE[fname] * n
                col = tuple(clamp(ch * s) for ch in c)
                # bantlar (derinlik ekseni boyunca)
                if p.get("bands") and axis:
                    c2, period = p["bands"]
                    idx = xx if axis == "x" else yy
                    if (idx // period) % 2 == 1:
                        col = tuple(clamp(ch * SHADE[fname]) for ch in c2)
                # benekler
                if p.get("spots") and rng.random() < p["spots"][1]:
                    col = tuple(clamp(ch * SHADE[fname]) for ch in p["spots"][0])
                # catlaklar
                if p.get("cracks") and fname != "under" and rng.random() < p["cracks"][2]:
                    col = p["cracks"][0] if rng.random() < 0.7 else p["cracks"][1]
                px[x0 + xx, y0 + yy] = col + (255,)
        # yamalar
        if p.get("patches"):
            pc, count = p["patches"]
            for _ in range(count):
                pw, ph = rng.randint(2, 4), rng.randint(2, 3)
                if rw < 2 or rh < 2:
                    continue
                sx, sy = rng.randint(0, max(0, rw - 1)), rng.randint(0, max(0, rh - 1))
                for yy in range(sy, min(rh, sy + ph)):
                    for xx in range(sx, min(rw, sx + pw)):
                        n = 1 + rng.uniform(-0.04, 0.04)
                        s = SHADE[fname] * n
                        px[x0 + xx, y0 + yy] = tuple(clamp(ch * s) for ch in pc) + (255,)
    # tek tek pikseller (yuz detaylari)
    for face, x, y, c in p.get("px", []):
        x0, y0, rw, rh, _ = regs[face]
        if 0 <= x < rw and 0 <= y < rh:
            px[x0 + x, y0 + y] = tuple(c) + (255,)


def make_texture(mob, parts):
    tw, th = pack(parts)
    img = Image.new("RGBA", (tw, th), (0, 0, 0, 0))
    rng = random.Random(sum(ord(ch) for ch in mob) * 7919)
    for p in parts:
        paint(img, p, rng)
    out = os.path.join(ASSETS, "textures/entity", mob + ".png")
    os.makedirs(os.path.dirname(out), exist_ok=True)
    img.save(out)
    return tw, th


# --------------------------------------------------------------------------
# Java ModModels uretimi
# --------------------------------------------------------------------------
def fl(v):
    s = repr(float(v))
    if s.endswith(".0"):
        s = s[:-2]
    return s + "F"


def java_for(mob, parts, tw, th):
    lines = []
    lines.append(f"    public static LayerDefinition build_{mob}() {{")
    lines.append("        MeshDefinition mesh = new MeshDefinition();")
    lines.append("        PartDefinition root = mesh.getRoot();")
    done = {}
    # ebeveynsizler once, sonra cocuklar
    ordered = [p for p in parts if not p["parent"]] + [p for p in parts if p["parent"]]
    for p in ordered:
        parent = "root" if not p["parent"] else "p_" + p["parent"]
        ox, oy, oz = p["off"]
        sw, sh, sd = p["size"]
        u, v = p["uv"]
        cube = (f"CubeListBuilder.create().texOffs({u}, {v})"
                f".addBox({fl(ox)}, {fl(oy)}, {fl(oz)}, {fl(sw)}, {fl(sh)}, {fl(sd)})")
        px, py, pz = p["pivot"]
        rx, ry, rz = p["rot"]
        if rx == 0 and ry == 0 and rz == 0:
            pose = f"PartPose.offset({fl(px)}, {fl(py)}, {fl(pz)})"
        else:
            pose = f"PartPose.offsetAndRotation({fl(px)}, {fl(py)}, {fl(pz)}, {fl(rx)}, {fl(ry)}, {fl(rz)})"
        lines.append(f'        PartDefinition p_{p["name"]} = {parent}.addOrReplaceChild("{p["name"]}", {cube}, {pose});')
    lines.append(f"        return LayerDefinition.create(mesh, {tw}, {th});")
    lines.append("    }")
    return "\n".join(lines)


def gen_models():
    body = []
    names = []
    for mob, parts in MOBS.items():
        tw, th = make_texture(mob, parts)
        body.append(java_for(mob, parts, tw, th))
        names.append(mob)
    consts = "\n".join(
        f'    public static final ModelLayerLocation {m.upper()} = layer("{m}");' for m in names)
    regs = "\n".join(
        f"        event.registerLayerDefinition({m.upper()}, ModModels::build_{m});" for m in names)
    java = f"""// DOSYA OTOMATIK URETILDI: tools/gen_assets.py
package com.tnc.animals.client;

import com.tnc.animals.TncAnimals;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraft.resources.ResourceLocation;

public class ModModels {{
{consts}

    private static ModelLayerLocation layer(String name) {{
        return new ModelLayerLocation(new ResourceLocation(TncAnimals.MOD_ID, name), "main");
    }}

    public static void register(EntityRenderersEvent.RegisterLayerDefinitions event) {{
{regs}
    }}

""" + "\n\n".join(body) + "\n}\n"
    w(os.path.join(JAVA_DIR, "ModModels.java"), java)


# --------------------------------------------------------------------------
# Item dokulari (16x16)
# --------------------------------------------------------------------------
def outline(img, col=(38, 28, 28, 255)):
    src = img.copy()
    sp, dp = src.load(), img.load()
    W, H = img.size
    for y in range(H):
        for x in range(W):
            if sp[x, y][3] == 0:
                for dx, dy in ((1, 0), (-1, 0), (0, 1), (0, -1)):
                    nx, ny = x + dx, y + dy
                    if 0 <= nx < W and 0 <= ny < H and sp[nx, ny][3] > 0:
                        dp[x, y] = col
                        break


def new_item():
    img = Image.new("RGBA", (16, 16), (0, 0, 0, 0))
    return img, ImageDraw.Draw(img)


def item_crab_claw(cooked=False):
    img, d = new_item()
    base = (225, 120, 50) if cooked else (200, 60, 40)
    shade = (190, 85, 35) if cooked else (160, 40, 28)
    hi = (245, 170, 90) if cooked else (235, 110, 80)
    d.ellipse((2, 8, 9, 14), fill=base)
    d.polygon([(7, 9), (13, 2), (14, 4), (10, 10)], fill=base)
    d.polygon([(8, 11), (14, 8), (14, 10), (10, 13)], fill=shade)
    d.line([(4, 9), (7, 9)], fill=hi)
    d.line([(10, 5), (12, 3)], fill=hi)
    d.line([(3, 13), (8, 13)], fill=shade)
    outline(img)
    return img


def item_penguin_feather():
    img, d = new_item()
    d.polygon([(3, 13), (5, 7), (8, 4), (13, 2), (12, 7), (9, 10), (4, 13)], fill=(228, 234, 246))
    d.polygon([(8, 4), (13, 2), (12, 5), (9, 6)], fill=(70, 85, 130))
    d.line([(3, 14), (13, 3)], fill=(60, 70, 100))
    outline(img)
    return img


def item_raccoon_tail():
    img, d = new_item()
    for i in range(0, 11):
        x, y = 3 + i, 13 - i
        col = (120, 120, 128) if (i // 2) % 2 == 0 else (35, 35, 40)
        d.rectangle((x - 1, y - 1, x + 1, y + 1), fill=col)
    d.rectangle((12, 2, 14, 4), fill=(200, 200, 206))
    outline(img)
    return img


def item_glow_dust():
    img, d = new_item()
    d.polygon([(2, 13), (4, 9), (7, 7), (10, 8), (13, 12), (13, 13)], fill=(200, 240, 90))
    r = random.Random(5)
    for _ in range(14):
        x, y = r.randint(3, 12), r.randint(8, 13)
        if img.getpixel((x, y))[3] > 0:
            img.putpixel((x, y), (250, 255, 160, 255))
    for x, y in ((6, 4), (10, 3), (8, 6), (12, 6)):
        img.putpixel((x, y), (235, 255, 140, 255))
    outline(img, (70, 90, 20, 255))
    return img


def item_pebble_shard():
    img, d = new_item()
    d.polygon([(3, 11), (5, 5), (10, 3), (13, 7), (11, 13), (6, 13)], fill=(130, 128, 126))
    d.polygon([(5, 5), (10, 3), (8, 8)], fill=(168, 166, 162))
    d.polygon([(8, 8), (13, 7), (11, 13)], fill=(100, 98, 96))
    outline(img)
    return img


def item_mole_claw():
    img, d = new_item()
    d.polygon([(4, 13), (5, 7), (8, 3), (12, 2), (9, 5), (8, 9), (7, 13)], fill=(235, 225, 195))
    d.line([(5, 12), (6, 8)], fill=(170, 150, 110))
    d.line([(8, 5), (11, 3)], fill=(255, 250, 235))
    outline(img)
    return img


def item_magma_scale():
    img, d = new_item()
    d.polygon([(8, 2), (13, 5), (13, 11), (8, 14), (3, 11), (3, 5)], fill=(60, 40, 36))
    d.polygon([(8, 4), (11, 6), (11, 10), (8, 12), (5, 10), (5, 6)], fill=(255, 110, 30))
    d.line([(6, 7), (10, 9)], fill=(255, 190, 70))
    d.line([(8, 5), (8, 8)], fill=(255, 190, 70))
    outline(img)
    return img


def item_hare_foot():
    img, d = new_item()
    d.ellipse((4, 7, 11, 14), fill=(240, 244, 250))
    for x, y in ((4, 4), (7, 3), (10, 4)):
        d.ellipse((x, y, x + 2, y + 3), fill=(240, 244, 250))
    d.ellipse((6, 10, 9, 13), fill=(240, 160, 170))
    outline(img)
    return img


def item_capybara_fur():
    img, d = new_item()
    d.polygon([(3, 12), (4, 6), (7, 4), (10, 5), (13, 8), (12, 13)], fill=(139, 107, 74))
    for a, b in (((5, 7), (5, 11)), ((8, 6), (8, 12)), ((11, 8), (10, 12))):
        d.line([a, b], fill=(112, 86, 60))
    d.line([(6, 5), (9, 5)], fill=(169, 135, 96))
    outline(img)
    return img


ITEMS = {
    "crab_claw": lambda: item_crab_claw(False),
    "cooked_crab_claw": lambda: item_crab_claw(True),
    "penguin_feather": item_penguin_feather,
    "raccoon_tail": item_raccoon_tail,
    "glow_dust": item_glow_dust,
    "pebble_shard": item_pebble_shard,
    "mole_claw": item_mole_claw,
    "magma_scale": item_magma_scale,
    "hare_foot": item_hare_foot,
    "capybara_fur": item_capybara_fur,
}

# --------------------------------------------------------------------------
# Lang
# --------------------------------------------------------------------------
MOB_NAMES = {
    "crab": ("Crab", "Yengeç"),
    "penguin": ("Penguin", "Penguen"),
    "capybara": ("Capybara", "Kapibara"),
    "raccoon": ("Raccoon", "Rakun"),
    "bloom_cow": ("Bloom Cow", "Çiçek İnek"),
    "glowmoth": ("Glowmoth", "Parıltı Güvesi"),
    "pebble_tortoise": ("Pebble Tortoise", "Çakıl Kaplumbağası"),
    "dune_mole": ("Dune Mole", "Kum Köstebeği"),
    "magma_newt": ("Magma Newt", "Magma Semenderi"),
    "snow_hare": ("Snow Hare", "Kar Tavşanı"),
}
ITEM_NAMES = {
    "crab_claw": ("Crab Claw", "Yengeç Kıskacı"),
    "cooked_crab_claw": ("Cooked Crab Claw", "Pişmiş Yengeç Kıskacı"),
    "penguin_feather": ("Penguin Feather", "Penguen Tüyü"),
    "raccoon_tail": ("Raccoon Tail", "Rakun Kuyruğu"),
    "glow_dust": ("Glow Dust", "Parıltı Tozu"),
    "pebble_shard": ("Pebble Shard", "Çakıl Parçası"),
    "mole_claw": ("Mole Claw", "Köstebek Pençesi"),
    "magma_scale": ("Magma Scale", "Magma Pulu"),
    "hare_foot": ("Hare Foot", "Tavşan Ayağı"),
    "capybara_fur": ("Capybara Fur", "Kapibara Kürkü"),
}


def gen_lang():
    en, tr = {}, {}
    en["itemGroup.tncanimals"] = "Tnc Animals"
    tr["itemGroup.tncanimals"] = "Tnc Hayvanlar"
    for k, (e, t) in MOB_NAMES.items():
        en[f"entity.{MOD}.{k}"] = e
        tr[f"entity.{MOD}.{k}"] = t
        en[f"item.{MOD}.{k}_spawn_egg"] = f"{e} Spawn Egg"
        tr[f"item.{MOD}.{k}_spawn_egg"] = f"{t} Yumurtası"
    for k, (e, t) in ITEM_NAMES.items():
        en[f"item.{MOD}.{k}"] = e
        tr[f"item.{MOD}.{k}"] = t
    wj(os.path.join(ASSETS, "lang/en_us.json"), en)
    wj(os.path.join(ASSETS, "lang/tr_tr.json"), tr)


# --------------------------------------------------------------------------
# Item modelleri, loot, tarif, spawn
# --------------------------------------------------------------------------
def gen_item_models():
    for k in ITEMS:
        wj(os.path.join(ASSETS, f"models/item/{k}.json"),
           {"parent": "minecraft:item/generated", "textures": {"layer0": f"{MOD}:item/{k}"}})
        os.makedirs(os.path.join(ASSETS, "textures/item"), exist_ok=True)
        ITEMS[k]().save(os.path.join(ASSETS, f"textures/item/{k}.png"))
    for k in MOB_NAMES:
        wj(os.path.join(ASSETS, f"models/item/{k}_spawn_egg.json"),
           {"parent": "minecraft:item/template_spawn_egg"})


def pool(item, lo, hi, looting=1):
    return {
        "rolls": 1,
        "entries": [{
            "type": "minecraft:item",
            "name": item,
            "functions": [
                {"function": "minecraft:set_count", "count": {"type": "minecraft:uniform", "min": lo, "max": hi}},
                {"function": "minecraft:looting_enchant", "count": {"min": 0, "max": looting}},
            ],
        }],
    }


LOOT = {
    "crab": [(f"{MOD}:crab_claw", 0, 2)],
    "penguin": [(f"{MOD}:penguin_feather", 0, 2), ("minecraft:cod", 0, 1)],
    "capybara": [(f"{MOD}:capybara_fur", 0, 2), ("minecraft:leather", 0, 1)],
    "raccoon": [(f"{MOD}:raccoon_tail", 0, 1)],
    "bloom_cow": [("minecraft:leather", 0, 2), ("minecraft:beef", 1, 3),
                  ("minecraft:dandelion", 0, 2), ("minecraft:poppy", 0, 2)],
    "glowmoth": [(f"{MOD}:glow_dust", 0, 2)],
    "pebble_tortoise": [(f"{MOD}:pebble_shard", 1, 3)],
    "dune_mole": [(f"{MOD}:mole_claw", 0, 2), ("minecraft:sand", 0, 2)],
    "magma_newt": [(f"{MOD}:magma_scale", 0, 2), ("minecraft:magma_cream", 0, 1)],
    "snow_hare": [(f"{MOD}:hare_foot", 0, 1), ("minecraft:rabbit_hide", 0, 1), ("minecraft:rabbit", 0, 1)],
}


def gen_loot():
    for mob, entries in LOOT.items():
        wj(os.path.join(DATA, f"loot_tables/entities/{mob}.json"),
           {"type": "minecraft:entity", "pools": [pool(i, lo, hi) for i, lo, hi in entries]})


def gen_recipes():
    for kind, time, xp in (("smelting", 200, 0.35), ("smoking", 100, 0.35), ("campfire_cooking", 600, 0.35)):
        wj(os.path.join(DATA, f"recipes/cooked_crab_claw_{kind}.json"), {
            "type": f"minecraft:{kind}",
            "ingredient": {"item": f"{MOD}:crab_claw"},
            "result": f"{MOD}:cooked_crab_claw",
            "experience": xp,
            "cookingtime": time,
        })
    wj(os.path.join(DATA, "recipes/glowstone_from_glow_dust.json"), {
        "type": "minecraft:crafting_shaped", "pattern": ["##", "##"],
        "key": {"#": {"item": f"{MOD}:glow_dust"}},
        "result": {"item": "minecraft:glowstone"}})
    wj(os.path.join(DATA, "recipes/magma_block_from_scales.json"), {
        "type": "minecraft:crafting_shaped", "pattern": ["##", "##"],
        "key": {"#": {"item": f"{MOD}:magma_scale"}},
        "result": {"item": "minecraft:magma_block"}})
    wj(os.path.join(DATA, "recipes/arrow_from_penguin_feather.json"), {
        "type": "minecraft:crafting_shaped", "pattern": ["F", "S", "P"],
        "key": {"F": {"item": "minecraft:flint"}, "S": {"item": "minecraft:stick"},
                "P": {"item": f"{MOD}:penguin_feather"}},
        "result": {"item": "minecraft:arrow", "count": 4}})


SPAWNS = {
    # mob: (biomes, weight, min, max)
    "crab": ("#minecraft:is_beach", 12, 2, 4),
    "penguin": (["minecraft:snowy_plains", "minecraft:snowy_taiga", "minecraft:snowy_beach",
                 "minecraft:frozen_river", "minecraft:frozen_ocean", "minecraft:ice_spikes"], 10, 2, 5),
    "capybara": (["minecraft:swamp", "minecraft:mangrove_swamp", "minecraft:river", "minecraft:jungle"], 10, 2, 4),
    "raccoon": ("#minecraft:is_forest", 8, 1, 3),
    "bloom_cow": (["minecraft:flower_forest", "minecraft:meadow", "minecraft:sunflower_plains"], 12, 2, 4),
    "glowmoth": (["minecraft:dark_forest", "minecraft:swamp", "minecraft:mangrove_swamp", "minecraft:lush_caves"], 8, 1, 3),
    "pebble_tortoise": (["minecraft:stony_shore", "minecraft:windswept_hills", "minecraft:windswept_gravelly_hills",
                         "minecraft:windswept_forest", "minecraft:savanna_plateau"], 8, 1, 2),
    "dune_mole": (["minecraft:desert", "minecraft:badlands", "minecraft:eroded_badlands",
                   "minecraft:wooded_badlands"], 25, 1, 2),
    "magma_newt": (["minecraft:nether_wastes", "minecraft:basalt_deltas", "minecraft:crimson_forest"], 15, 1, 3),
    "snow_hare": (["minecraft:snowy_plains", "minecraft:snowy_taiga", "minecraft:grove",
                   "minecraft:snowy_slopes", "minecraft:taiga"], 10, 2, 4),
}


def gen_spawns():
    for mob, (biomes, wt, lo, hi) in SPAWNS.items():
        wj(os.path.join(DATA, f"forge/biome_modifier/{mob}.json"), {
            "type": "forge:add_spawns",
            "biomes": biomes,
            "spawners": {"type": f"{MOD}:{mob}", "weight": wt, "minCount": lo, "maxCount": hi},
        })


if __name__ == "__main__":
    gen_models()
    gen_item_models()
    gen_lang()
    gen_loot()
    gen_recipes()
    gen_spawns()
    print("Tamam: dokular, modeller, lang, loot, tarifler ve spawnlar uretildi.")
