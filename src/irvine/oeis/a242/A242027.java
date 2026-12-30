package irvine.oeis.a242;

import java.util.Arrays;
import java.util.function.IntFunction;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A242027 Number T(n,k) of endofunctions on [n] with cycles of k distinct lengths; triangle T(n,k), n&gt;=0, 0&lt;=k&lt;=A003056(n), read by rows.
 * @author Gregory Morse
 */
public class A242027 extends AbstractSequence {

  private final int mColumn;
  private int mN;
  private int mK = -1;
  private Z[][] mPerm = new Z[0][];

  /**
   * Select a single column or the whole triangle.
   * @param offset first row
   * @param column number of distinct lengths, or negative for all columns
   */
  protected A242027(final int offset, final int column) {
    super(offset);
    mColumn = column;
    mN = offset;
  }

  /** Construct the sequence. */
  public A242027() {
    this(0, -1);
  }

  /**
   * Attach a forest of rooted trees to the cyclic points.
   * @param n number of vertices
   * @param permutations counts by number of cyclic points
   * @return number of endofunctions
   */
  public static Z count(final int n, final IntFunction<Z> permutations) {
    if (n == 0) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (int j = 1; j <= n; ++j) {
      sum = sum.multiply(n).add(permutations.apply(j).multiply(Binomial.binomial(n - 1, j - 1)));
    }
    return sum;
  }

  private void build(final int limit) {
    final int max = mColumn < 0 ? (int) ((Math.sqrt(8L * limit + 1) - 1) / 2) : mColumn;
    mPerm = new Z[limit + 1][max + 1];
    for (final Z[] row : mPerm) {
      Arrays.fill(row, Z.ZERO);
    }
    mPerm[0][0] = Z.ONE;
    // Add all cycles of each length together, marking the length only once.
    for (int d = 1; d <= limit; ++d) {
      for (int n = limit; n >= d; --n) {
        Z ways = Functions.FACTORIAL.z(n);
        for (int m = 1; m * d <= n; ++m) {
          ways = ways.divide((long) d * m);
          final int r = n - m * d;
          final Z factor = ways.divide(Functions.FACTORIAL.z(r));
          for (int k = 1; k <= max && k <= d && k * (k - 1L) <= 2L * r; ++k) {
            if (!mPerm[r][k - 1].isZero()) {
              mPerm[n][k] = mPerm[n][k].add(mPerm[r][k - 1].multiply(factor));
            }
          }
        }
      }
    }
  }

  @Override
  public Z next() {
    if (mColumn < 0 && ++mK * (mK + 1L) / 2 > mN) {
      ++mN;
      mK = 0;
    }
    if (mN >= mPerm.length) {
      build(Math.max(8, Integer.highestOneBit(mN) * 2 - 1));
    }
    return mColumn < 0 ? count(mN, j -> mPerm[j][mK]) : count(mN++, j -> mPerm[j][mColumn]);
  }
}
