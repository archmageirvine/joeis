package irvine.oeis;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Burnside enumeration of oriented tiles on a square board or torus.
 * @author Gregory Morse
 */
public class SquareTileOrbits extends Sequence1 {

  // Operations 0..3 rotate by quarter turns; 4..7 transpose first.
  /** Allowed symmetries of a board or of a tile. */
  protected enum Symmetry {
    IDENTITY(0), HALF_TURN(0, 2), ROTATIONS(0, 1, 2, 3),
    TRANSPOSE(0, 4), AXIS(0, 5), AXES(0, 2, 5, 7), DIAGONALS(0, 2, 4, 6),
    SQUARE(0, 1, 2, 3, 4, 5, 6, 7);

    private final int[] mOps;

    Symmetry(final int... ops) {
      mOps = ops;
    }

    private boolean contains(final int op) {
      return Arrays.binarySearch(mOps, op) >= 0;
    }
  }

  private final boolean mTorus;
  private final Symmetry mGroup;
  private final Symmetry mTile;
  private final int mBits;
  private int mN = 0;

  /**
   * Construct the sequence.
   * @param torus allow translations
   * @param group board symmetries
   * @param tile stabilizer of one tile (two distinct tiles if equal to the group)
   */
  protected SquareTileOrbits(final boolean torus, final Symmetry group, final Symmetry tile) {
    mTorus = torus;
    mGroup = group;
    mTile = tile;
    mBits = group == tile ? 1 : Integer.numberOfTrailingZeros(group.mOps.length / tile.mOps.length);
  }

  private int choices(final int op) {
    // Log base two of the number of fixed orientations, or -1 for none.
    // In the full group a single mirror fixes half of the orientations
    // for both reflections in its conjugacy class.
    if (mGroup == Symmetry.SQUARE && op >= 4 && (mTile == Symmetry.AXIS || mTile == Symmetry.TRANSPOSE)) {
      return mTile.contains(4 + (op & 1)) ? 1 : -1;
    }
    return mTile.contains(op) ? mBits : -1;
  }

  private int image(final int op, final int x, final int y) {
    final int r = op < 4 ? x : y;
    final int c = op < 4 ? y : x;
    switch (op & 3) {
      case 0:
        return r * mN + c;
      case 1:
        return c * mN + mN - 1 - r;
      case 2:
        return mN * mN - 1 - r * mN - c;
      default:
        return (mN - 1 - c) * mN + r;
    }
  }

  private Z fixed(final int op, final int a, final int b, final boolean[] seen) {
    if (op == 0) {
      // The order of a translation is n / gcd(n, a, b).
      return Z.ONE.shiftLeft((long) mBits * mN * Functions.GCD.i(mN, Functions.GCD.i(a, b)));
    }
    Arrays.fill(seen, false);
    long bits = 0;
    for (int i = 0; i < seen.length; ++i) {
      if (!seen[i]) {
        int j = i;
        int length = 0;
        do {
          seen[j] = true;
          final int t = image(op, j / mN, j % mN);
          j = ((t / mN + a) % mN) * mN + (t % mN + b) % mN;
          ++length;
        } while (j != i);
        final int power = op < 4 ? (op * length) & 3 : (length & 1) * op;
        final int free = choices(power);
        if (free < 0) {
          return Z.ZERO;
        }
        bits += free;
      }
    }
    return Z.ONE.shiftLeft(bits);
  }

  private int multiplicity(final int op, final int a, final int b, final boolean[] done) {
    if (!mTorus || op == 0) {
      return 1;
    }
    // Conjugating by a translation v adds v - Rv to the shift.
    final int origin = image(op, 0, 0);
    int count = 0;
    for (int x = 0; x < mN; ++x) {
      for (int y = 0; y < mN; ++y) {
        final int t = image(op, x, y);
        final int u = (a + x + origin / mN - t / mN + mN) % mN;
        final int v = (b + y + origin % mN - t % mN + mN) % mN;
        final int index = u * mN + v;
        if (!done[index]) {
          done[index] = true;
          ++count;
        }
      }
    }
    return count;
  }

  @Override
  public Z next() {
    ++mN;
    final int shifts = mTorus ? mN : 1;
    final boolean[] seen = new boolean[mN * mN];
    Z sum = Z.ZERO;
    for (final int op : mGroup.mOps) {
      final boolean[] done = new boolean[shifts * shifts];
      for (int a = 0; a < shifts; ++a) {
        for (int b = 0; b < shifts; ++b) {
          if (!done[a * shifts + b]) {
            sum = sum.add(fixed(op, a, b, seen).multiply(multiplicity(op, a, b, done)));
          }
        }
      }
    }
    return sum.divide((long) shifts * shifts * mGroup.mOps.length);
  }
}
