package irvine.oeis.a230;

import irvine.math.z.Z;
import irvine.oeis.FactorialDescent;
import irvine.oeis.Sequence1;

/**
 * A230420 Triangle T(n,k) giving the number of terms of A219666 which have n digits (A084558) in their factorial base expansion and whose most significant digit (A099563) in that base is k.
 * @author Gregory Morse
 */
public class A230420 extends Sequence1 {

  private final FactorialDescent mTree = new FactorialDescent();
  private final FactorialDescent.Statistic mStatistic;
  private final boolean mReverse;
  private Z[] mRow = new Z[0];
  private int mK;

  protected A230420(final FactorialDescent.Statistic statistic, final boolean reverse) {
    mStatistic = statistic;
    mReverse = reverse;
  }

  /** Construct the sequence. */
  public A230420() {
    this(FactorialDescent.Statistic.COUNT, false);
  }

  @Override
  public Z next() {
    if (mK == mRow.length) {
      mRow = mTree.row(mRow.length + 1, mStatistic);
      mK = 0;
    }
    final int k = mK++;
    return mRow[mReverse ? mRow.length - 1 - k : k];
  }
}
