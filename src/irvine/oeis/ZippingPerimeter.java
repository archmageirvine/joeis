package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Fibbinary boundary conditions and local gluing checks for McKenna's motifs.
 * @author Gregory Morse
 */
public final class ZippingPerimeter {

  private static final int BOTTOM = 0;
  private static final int RIGHT = 1;
  private static final int TOP = 2;
  private static final int LEFT = 3;
  private static final int REVERSE = 4;
  private static final int MISSING = -1;
  private static final int[][] PATCHES = plausiblePatches();

  private ZippingPerimeter() {
  }

  private static int[] orientedBoundary(final int width, final long mode) {
    final int[] tiles = new int[width * width];
    Arrays.fill(tiles, MISSING);
    // Outer track, inner track, crossing from outer, crossing from inner.
    final int[][] tracks = {{LEFT | REVERSE, RIGHT, BOTTOM, TOP}, {TOP | REVERSE, BOTTOM, LEFT, RIGHT},
                            {BOTTOM, TOP | REVERSE, RIGHT | REVERSE, LEFT | REVERSE}, {RIGHT | REVERSE, LEFT, TOP, BOTTOM}};
    for (int side = 0; side < 4; ++side) {
      int track = 0;
      for (int t = 0; t < width; ++t) {
        final int cell;
        switch (side) {
          case 0:
            cell = t * width;
            break;
          case 1:
            cell = width * (width - 1) + t;
            break;
          case 2:
            cell = width - 1 - t;
            break;
          default:
            cell = (width - t) * width - 1;
            break;
        }
        final boolean crosses = ((mode >>> Math.min(t, width - 1 - t)) & 1) != 0;
        if (tiles[cell] == MISSING) {
          tiles[cell] = tracks[side][crosses ? track + 2 : track];
        }
        if (crosses) {
          track ^= 1;
        }
      }
    }
    return tiles;
  }

  private static boolean draw(final int x, final int y, final int type, final int stride,
                              final int[] successor, final boolean[] incoming) {
    final int southwest = y * stride + x;
    final int orientation = type & 3;
    final int start = southwest + ((orientation == RIGHT || orientation == TOP) ? 1 : 0)
      + ((orientation == TOP || orientation == LEFT) ? stride : 0);
    final int end;
    switch (orientation) {
      case BOTTOM:
        end = start + 1;
        break;
      case RIGHT:
        end = start + stride;
        break;
      case TOP:
        end = start - 1;
        break;
      default:
        end = start - stride;
        break;
    }
    final int from = (type & REVERSE) == 0 ? start : end;
    final int to = (type & REVERSE) == 0 ? end : start;
    if (successor[from] != 0 || incoming[to] || successor[to] == from + 1) {
      return false;
    }
    successor[from] = to + 1;
    incoming[to] = true;
    return true;
  }

  private static boolean agrees(final int a, final int b, final int faceA, final int faceB) {
    final boolean opposite = ((a ^ b) & REVERSE) != 0;
    final boolean crossed = (a & 3) == faceA || (b & 3) == faceB;
    return opposite == crossed;
  }

  private static int[][] plausiblePatches() {
    final List<int[]> patches = new ArrayList<>();
    for (int encoding = 0; encoding < 4096; ++encoding) {
      final int[] q = {encoding & 7, (encoding >>> 3) & 7, (encoding >>> 6) & 7, encoding >>> 9};
      if (!agrees(q[0], q[1], RIGHT, LEFT) || !agrees(q[2], q[3], RIGHT, LEFT)
          || !agrees(q[0], q[2], TOP, BOTTOM) || !agrees(q[1], q[3], TOP, BOTTOM)) {
        continue;
      }
      final int[] successor = new int[9];
      final boolean[] incoming = new boolean[9];
      boolean valid = true;
      for (int k = 0; k < 4; ++k) {
        if (!draw(k & 1, k >>> 1, q[k], 3, successor, incoming)) {
          valid = false;
          break;
        }
      }
      if (valid) {
        patches.add(q);
      }
    }
    return patches.toArray(new int[0][]);
  }

  /**
   * Return the number of local perimeter patterns.
   */
  public static int patchCount() {
    return PATCHES.length;
  }

  private static boolean safe(final int width, final int[] perimeter) {
    final int stride = 2 * width + 1;
    final int[] successor = new int[stride * stride];
    final boolean[] incoming = new boolean[successor.length];
    for (final int[] patch : PATCHES) {
      Arrays.fill(successor, 0);
      Arrays.fill(incoming, false);
      for (int q = 0; q < 4; ++q) {
        final int rotation = patch[q] & 3;
        final int offsetX = (q & 1) * width;
        final int offsetY = (q >>> 1) * width;
        for (int j = 0; j < perimeter.length; ++j) {
          final int type = perimeter[j];
          if (type != MISSING) {
            int x = j % width;
            int y = j / width;
            for (int k = 0; k < rotation; ++k) {
              final int oldX = x;
              x = width - 1 - y;
              y = oldX;
            }
            final int newType = ((type + rotation) & 3) | ((type ^ patch[q]) & REVERSE);
            if (!draw(offsetX + x, offsetY + y, newType, stride, successor, incoming)) {
              return false;
            }
          }
        }
      }
    }
    return true;
  }

  /**
   * Return the compatible boundary choices.
   */
  public static int[] verifiedChoices(final int width, final long mode) {
    final int[] perimeter = orientedBoundary(width, mode);
    // Contacts between substituted copies lie among four neighboring
    // perimeters. A valid 2 X 2 tile patch has unique directed edges and
    // reverses tile parity exactly when crossing an owned edge.
    if (!safe(width, perimeter)) {
      throw new UnsupportedOperationException("The zipping perimeter did not pass the substitution check");
    }
    for (int i = 0; i < perimeter.length; ++i) {
      perimeter[i] = perimeter[i] == MISSING ? 15 : 1 << (perimeter[i] & 3);
    }
    return perimeter;
  }
}
