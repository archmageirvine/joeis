package irvine.oeis.a392;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A392234 Number of partitions of [n] having a gapless set of block sizes.
 * @author Gregory Morse
 */
public class A392234 extends Sequence0 {

  private final List<Z[]> mRows = new ArrayList<>();
  private final List<Z[]> mBinomial = new ArrayList<>();
  private final boolean mDistinct;

  protected A392234(final boolean distinct) {
    mDistinct = distinct;
  }

  /** Construct the sequence. */
  public A392234() {
    this(false);
  }

  @Override
  public Z next() {
    final int n = mRows.size();
    final Z[] row = new Z[n + 1];
    final Z[] binomial = new Z[n + 1];
    binomial[0] = Z.ONE;
    mBinomial.add(binomial);
    Z sum = n == 0 ? Z.ONE : Z.ZERO;
    for (int k = 1; k <= n; ++k) {
      binomial[k] = binomial[k - 1].multiply(n - k + 1).divide(k);
      // After removing all blocks of minimum size k, the next minimum must be k + 1.
      Z ways = Z.ONE;
      Z count = Z.ZERO;
      for (int j = 1, r = n - k; r >= 0; ++j, r -= k) {
        ways = ways.multiply(mBinomial.get(r + k)[k]).divide(j);
        if (r == 0) {
          count = count.add(ways);
        } else if (r > k) {
          count = count.add(ways.multiply(mRows.get(r)[k + 1]));
        }
        if (mDistinct) {
          break;
        }
      }
      row[k] = count;
      sum = sum.add(count);
    }
    mRows.add(row);
    return sum;
  }
}
