package irvine.oeis.a365;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A365543 Triangle read by rows where T(n,k) is the number of integer partitions of n with a submultiset summing to k.
 * @author Gregory Morse
 */
public class A365543 extends AbstractSequence {

  private final boolean mStrict;
  private final int mFirst;
  private final int mDrop;
  private int mN;
  private int mK;
  private Z[] mRow = new Z[0];

  protected A365543(final int offset, final boolean strict, final int first, final int drop) {
    super(offset);
    mN = offset - 1;
    mStrict = strict;
    mFirst = first;
    mDrop = drop;
  }

  /** Construct the sequence. */
  public A365543() {
    this(0, false, 0, 0);
  }

  protected boolean include(final Z sums, final int k) {
    return sums.testBit(k);
  }

  private void count(final int n, final int max, final Z sums) {
    if (n == 0) {
      for (int k = mFirst; k < mRow.length; ++k) {
        if (include(sums, k)) {
          mRow[k] = mRow[k].add(1);
        }
      }
      return;
    }
    for (int j = Math.min(n, max); j > 0; --j) {
      if (mStrict && (long) j * (j + 1) / 2 < n) {
        break;
      }
      count(n - j, mStrict ? j - 1 : j, sums.or(sums.shiftLeft(j)));
    }
  }

  @Override
  public Z next() {
    if (++mK >= mRow.length) {
      mRow = new Z[++mN + 1 - mDrop];
      Arrays.fill(mRow, Z.ZERO);
      mK = mFirst;
      count(mN, mN, Z.ONE);
    }
    return mRow[mK];
  }
}
