package irvine.oeis;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * Weight partitions of a labeled set of size d*n by a sequence applied
 * to the number of blocks, restricting every block size to a multiple of d.
 * @author Gregory Morse
 */
public class MultipleBlockTransform extends Sequence0 {

  private final int mD;
  private final Sequence mSeq;
  private final List<Z> mWeights = new ArrayList<>();
  private final List<Z[]> mRows = new ArrayList<>();

  /**
   * Construct the transform.
   * @param d block size divisor
   * @param seq weights starting with the empty partition
   */
  public MultipleBlockTransform(final int d, final Sequence seq) {
    if (d < 1) {
      throw new IllegalArgumentException();
    }
    mD = d;
    mSeq = seq;
  }

  @Override
  public Z next() {
    final int n = mRows.size();
    mWeights.add(mSeq.next());
    final Z[] row = new Z[n + 1];
    row[0] = n == 0 ? Z.ONE : Z.ZERO;
    Z sum = row[0].multiply(mWeights.get(0));
    for (int k = 1; k <= n; ++k) {
      // Leave d*j elements outside the block containing label 1.
      Z count = Z.ZERO;
      for (int j = k - 1; j < n; ++j) {
        count = count.add(Binomial.binomial((long) mD * n - 1, (long) mD * j).multiply(mRows.get(j)[k - 1]));
      }
      row[k] = count;
      sum = sum.add(count.multiply(mWeights.get(k)));
    }
    mRows.add(row);
    return sum;
  }
}
