package irvine.oeis.a347;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a001.A001113;

/**
 * A347932 Least m such that the first n digits (after the decimal point) of e and Sum_{k=0..m} 1/k! are the same.
 * @author Gregory Morse
 */
public class A347932 extends Sequence1 {

  private final A001113 mDigits = new A001113();
  private Z mPrefix = mDigits.next();
  private Z mScale = Z.TEN;
  private Z mSum = Z.ONE;
  private Z mFact = Z.ONE;
  private long mK = 0;

  @Override
  public Z next() {
    mPrefix = mPrefix.multiply(10).add(mDigits.next());
    while (mSum.multiply(mScale).divide(mFact).compareTo(mPrefix) < 0) {
      mFact = mFact.multiply(++mK);
      mSum = mSum.multiply(mK).add(1);
    }
    mScale = mScale.multiply(10);
    return Z.valueOf(mK);
  }
}
