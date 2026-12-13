package irvine.math.lattice;

/**
 * Vertex-edge graph of the thinnest five-neighbor packing by congruent hexagons.
 * @author Gregory Morse
 */
public class HexagonPackingLattice extends SquareLattice {

  private static final int[] DX = {1, 0, -1, -1, 0, 1};
  private static final int[] DY = {0, 1, 1, 0, -1, -1};
  private static final long[] STEPS = {1, Y1, Y1 - 1, -1, -Y1, 1 - Y1};

  // One representative of each omitted edge in the (14,0), (2,4) cell.
  private static final int[][] GAPS = {
    {1, 0, 0}, {2, 0, 1}, {2, 1, 2}, {1, 2, 3}, {0, 2, 4}, {0, 1, 5},
    {6, 0, 0}, {9, 2, 0}, {10, 2, 1}, {10, 3, 2}, {9, 2, 2}, {8, 3, 1},
  };
  private static final int[][] MASKS = buildMasks();

  private static int cellX(final long x, final long y) {
    return Math.floorMod(x - 2 * Math.floorDiv(y, 4), 14);
  }

  private static boolean vertex(final int x, final int y) {
    return (x & y & 1) == 0;
  }

  private static int[][] buildMasks() {
    final int[][] masks = new int[4][14];
    for (int y = 0; y < 4; ++y) {
      for (int x = 0; x < 14; ++x) {
        if (vertex(x, y)) {
          for (int d = 0; d < DX.length; ++d) {
            if (vertex(x + DX[d], y + DY[d])) {
              masks[y][x] |= 1 << d;
            }
          }
        }
      }
    }
    for (final int[] gap : GAPS) {
      final int x = gap[0];
      final int y = gap[1];
      final int d = gap[2];
      masks[y][x] &= ~(1 << d);
      final int a = x + DX[d];
      final int b = y + DY[d];
      masks[Math.floorMod(b, 4)][cellX(a, b)] &= ~(1 << ((d + 3) % 6));
    }
    return masks;
  }

  private int mask(final long point) {
    final long y = y(point);
    return MASKS[Math.floorMod(y, 4)][cellX(x(point), y)];
  }

  @Override
  public int neighbourCount(final long point) {
    return Integer.bitCount(mask(point));
  }

  @Override
  public long neighbour(final long point, final int neighbourNumber) {
    int mask = mask(point);
    for (int k = 0; k < neighbourNumber; ++k) {
      mask &= mask - 1;
    }
    return point + STEPS[Integer.numberOfTrailingZeros(mask)];
  }

  @Override
  public long distanceBound(final long point) {
    final long x = x(point);
    final long y = y(point);
    return Math.max(Math.abs(x + y), Math.max(Math.abs(x), Math.abs(y)));
  }

  @Override
  public long norm(final long point) {
    final long x = x(point);
    final long y = y(point);
    return x * x + x * y + y * y;
  }
}
