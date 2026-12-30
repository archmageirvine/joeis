package irvine.oeis.a055;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence2;
import irvine.oeis.a052.A052265;

/**
 * A055127 Triangle T(n,k) of numbers of proper k-covers of an unlabeled n-set, k=1..2^n-2.
 * @author Gregory Morse
 */
public class A055127 extends Sequence2 {

  private final Sequence mSeq = new A052265().skip(2);
  private Z[] mRow = row(2);
  private Z[] mPrevious;
  private Z mProper;
  private int mK = 1;

  // Divide by 1+x to exclude the empty subset.
  private Z[] row(final int size) {
    final Z[] row = new Z[size];
    row[0] = mSeq.next();
    for (int k = 1; k < size; ++k) {
      row[k] = mSeq.next().subtract(row[k - 1]);
    }
    mSeq.next();
    return row;
  }

  @Override
  public Z next() {
    if (++mK >= mRow.length - 1) {
      mPrevious = mRow;
      mRow = row(2 * mRow.length);
      mProper = Z.ONE;
      mK = 1;
    }
    // Exclude the full set too. Deleting one uncovered point gives
    // a bijection from noncovers to families on one fewer point.
    mProper = mRow[mK].subtract(mProper);
    return mK < mPrevious.length ? mProper.subtract(mPrevious[mK]) : mProper;
  }
}
