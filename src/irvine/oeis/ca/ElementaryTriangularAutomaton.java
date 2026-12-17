package irvine.oeis.ca;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Elementary triangular automata started at a single occupied cell.
 * Cells are triples with sum 0 or 1. Neighbors change one coordinate by
 * +1 or -1 respectively. By permutation symmetry we need only x >= y >= z.
 * @author Gregory Morse
 */
public class ElementaryTriangularAutomaton extends Sequence0 {

  /** Observable of the current generation. */
  public enum Output {
    /** Initial cell. */
    CENTER,
    /** Any nearest neighbor. */
    NEIGHBOR,
    /** Any cell at distance two. */
    SECOND_NEIGHBOR,
    /** Total number of occupied cells. */
    POPULATION,
    /** Binary word along a ray parallel to a side. */
    SLICE
  }

  private final int mRule;
  private final Output mOutput;
  private int mN = -1;
  private int mBackground;
  // Row x, bit t = -z. Store differences from the uniform background.
  private long[][] mUp = {{1}};
  private long[][] mDown = {{0}};
  private long[][] mNextUp;
  private long[][] mNextDown;

  /**
   * Construct the automaton.
   * @param rule bit 4s+k gives the new state of a cell in state s with k occupied neighbors
   * @param output quantity to return
   */
  public ElementaryTriangularAutomaton(final int rule, final Output output) {
    if (rule < 0 || rule > 255 || (output == Output.POPULATION && (rule & 1) != 0)) {
      throw new IllegalArgumentException();
    }
    mRule = rule;
    mOutput = output;
  }

  private static long[][] grow(final long[][] old, final int size) {
    final long[][] grid = new long[size][];
    for (int k = 0; k < size; ++k) {
      final int words = (Math.min(size - 1, 2 * k + 1) >>> 6) + 1;
      grid[k] = k < old.length ? Arrays.copyOf(old[k], words) : new long[words];
    }
    return grid;
  }

  private static long bit(final long[] row, final int t) {
    return (row[t >>> 6] >>> t) & 1;
  }

  private static void set(final long[] row, final int t, final long value) {
    row[t >>> 6] = (row[t >>> 6] & ~(1L << t)) | (value << t);
  }

  // At a reflection axis the two neighbors off the axis are equivalent.
  private void reflect(final int radius) {
    for (int x = 1; x <= radius; ++x) {
      if ((x & 1) == 1) {
        set(mUp[x], x / 2, bit(mUp[x], x / 2 + 1));
      } else {
        set(mDown[x], x / 2 - 1, bit(mDown[x], x / 2));
      }
      if (2 * x <= radius) {
        set(mDown[x], 2 * x, bit(mDown[x + 1], 2 * x));
      }
      if (2 * x - 1 <= radius) {
        set(mUp[x - 1], 2 * x - 1, bit(mUp[x], 2 * x - 1));
      }
    }
  }

  private static long evolve(final long cell, final long a, final long b, final long c, final int rule) {
    final long odd = a ^ b ^ c;
    final long two = (a & b) | ((a ^ b) & c);
    final long zero = -(long) (rule & 1) ^ (cell & -((rule >>> 4 ^ rule) & 1L));
    final long one = -(rule >>> 1 & 1L) ^ (cell & -((rule >>> 5 ^ rule >>> 1) & 1L));
    final long pair = -(rule >>> 2 & 1L) ^ (cell & -((rule >>> 6 ^ rule >>> 2) & 1L));
    final long three = -(rule >>> 3 & 1L) ^ (cell & -((rule >>> 7 ^ rule >>> 3) & 1L));
    return (~two & ((~odd & zero) | (odd & one))) | (two & ((~odd & pair) | (odd & three)));
  }

  private long step(final int radius) {
    if (mUp.length <= radius + 1) {
      final int size = Math.max(16, 2 * radius + 3);
      mUp = grow(mUp, size);
      mDown = grow(mDown, size);
      mNextUp = grow(new long[0][], size);
      mNextDown = grow(new long[0][], size);
    }
    // Complementing all four inputs reverses the order of the eight rule bits.
    final int rule = mBackground == 0 ? mRule : Integer.reverse(mRule) >>> 24;
    mBackground = rule & 1;
    final int delta = mBackground == 0 ? rule : rule ^ 255;
    reflect(radius);
    final int center = (int) (mUp[0][0] & 1);
    mNextUp[0][0] = delta >>> (4 * center + 3 * (int) bit(mDown[1], 0)) & 1;
    long total = mNextUp[0][0];
    for (int x = 1; x <= radius; ++x) {
      final long[] u = mUp[x];
      final long[] d = mDown[x];
      final long[] nu = mNextUp[x];
      final long[] nd = mNextDown[x];
      final int first = x / 2;
      final int last = Math.min(radius, 2 * x);
      final int end = last >>> 6;
      for (int k = first >>> 6; k <= end; ++k) {
        final long left = (d[k] << 1) | (k == 0 ? 0 : d[k - 1] >>> 63);
        final long right = (u[k] >>> 1) | (k + 1 < u.length ? u[k + 1] << 63 : 0);
        nu[k] = evolve(u[k], d[k], left, mDown[x + 1][k], delta);
        nd[k] = evolve(d[k], u[k], right, k < mUp[x - 1].length ? mUp[x - 1][k] : 0, delta);
      }
      nu[first >>> 6] &= -1L << first;
      nd[first >>> 6] &= -1L << first;
      nu[end] &= -1L >>> (63 - (last & 63));
      nd[end] &= -1L >>> (63 - (last & 63));
      if ((x & 1) == 1) {
        set(nu, first, 0);
      }
      if (last == 2 * x) {
        set(nd, last, 0);
      }
      if (mOutput == Output.POPULATION) {
        for (int k = first >>> 6; k <= end; ++k) {
          total += 6L * (Long.bitCount(nu[k]) + Long.bitCount(nd[k]));
        }
        // Orbits on a reflection axis have only three cells.
        total -= 3 * bit((x & 1) == 0 ? nu : nd, first);
        if (2 * x <= radius) {
          total -= 3 * bit(nu, 2 * x);
        }
        if (2 * x - 1 <= radius) {
          total -= 3 * bit(nd, 2 * x - 1);
        }
      }
    }
    final long[][] up = mUp;
    final long[][] down = mDown;
    mUp = mNextUp;
    mDown = mNextDown;
    mNextUp = up;
    mNextDown = down;
    return total;
  }

  private Z slice() {
    Z result = Z.ZERO;
    // The initial cell supplies the least significant bit.
    for (int k = mN; k >= 0; --k) {
      final long v = (k & 1) == 0 ? bit(mUp[k / 2], k / 2) : bit(mDown[k / 2 + 1], k / 2);
      result = result.multiply2().add(v ^ mBackground);
    }
    return result;
  }

  @Override
  public Z next() {
    if (++mN == 0) {
      return mOutput == Output.NEIGHBOR || mOutput == Output.SECOND_NEIGHBOR ? Z.ZERO : Z.ONE;
    }
    final long total = step((mN + 1) / 2);
    switch (mOutput) {
      case CENTER:
        return Z.valueOf(bit(mUp[0], 0) ^ mBackground);
      case NEIGHBOR:
        return Z.valueOf(bit(mDown[1], 0) ^ mBackground);
      case SECOND_NEIGHBOR:
        return Z.valueOf(bit(mUp[1], 1) ^ mBackground);
      case SLICE:
        return slice();
      default:
        return Z.valueOf(total);
    }
  }
}
