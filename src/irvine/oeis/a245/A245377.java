package irvine.oeis.a245;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A245377 Number of 2-alternating permutations of 1,2,...,n, that is, a(n) is the number of down/up permutations (A000111) of 1,2,...,n such that any two consecutive terms differ by at least two.
 * @author Gregory Morse
 */
public class A245377 extends Sequence0 {
  private int mN = -1;
  private Z[][] mPrior;
  private Z[][] mLast = {{Z.ONE}};

  private static void append(final Z[][] out, final Z[][] previous, final int length, final boolean pair) {
    for (int blocks = 0; blocks < previous.length; ++blocks) {
      final Z[] old = previous[blocks];
      if (old == null) {
        continue;
      }
      if (out[blocks + 1] == null) {
        out[blocks + 1] = new Z[blocks + 1];
        Arrays.fill(out[blocks + 1], Z.ZERO);
      }
      final Z[] row = out[blocks + 1];
      if (blocks == 0) {
        row[0] = pair ? row[0].subtract(1) : row[0].add(1);
      } else {
        Z sum = Z.ZERO;
        if ((length & 1) == 1) {
          for (int rank = blocks - 1; rank >= 0; --rank) {
            sum = sum.add(old[rank]);
            row[rank] = pair ? row[rank].subtract(sum) : row[rank].add(sum);
          }
        } else {
          for (int rank = 1; rank <= blocks; ++rank) {
            sum = sum.add(old[rank - 1]);
            row[rank] = pair ? row[rank].subtract(sum) : row[rank].add(sum);
          }
        }
      }
    }
  }

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    // In inclusion-exclusion the marked successions form disjoint
    // pairs: two consecutive unit steps would make a repeated label.
    // Their orientations are forced by parity, and comparisons between
    // contracted blocks depend only on block rank.
    final Z[][] layer = new Z[mN + 1][];
    append(layer, mLast, mN - 1, false);
    if (mPrior != null) {
      append(layer, mPrior, mN - 2, true);
    }
    mPrior = mLast;
    mLast = layer;
    Z result = Z.ZERO;
    for (final Z[] row : layer) {
      if (row != null) {
        for (final Z count : row) {
          result = result.add(count);
        }
      }
    }
    return result;
  }
}
