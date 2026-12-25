package irvine.oeis.a139;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.transform.FactorialDigitArithmetic;

/**
 * A139365 Array of digit sums of factorial representation of numbers 0,1,...,n!-1 for n &gt;= 1.
 * @author Gregory Morse
 */
public class A139365 extends Sequence0 {

  private Z mIndex = Z.ZERO;
  private Z mLimit = Z.ONE;
  private long mRow;

  @Override
  public Z next() {
    if (mIndex.equals(mLimit)) {
      mLimit = mLimit.multiply(++mRow);
      mIndex = Z.ZERO;
    }
    final Z term = Z.valueOf(FactorialDigitArithmetic.sum(mIndex));
    mIndex = mIndex.add(1);
    return term;
  }
}
