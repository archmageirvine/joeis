package irvine.oeis.a164;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a000.A000045;

/**
 * A164018 The index values of the smallest and the largest n-digit Fibonacci numbers.
 * @author Gregory Morse
 */
public class A164018 extends Sequence1 {

  private final A000045 mFibonacci = new A000045();
  private Z mFib = mFibonacci.next();
  private Z mLimit = Z.TEN;
  private long mIndex = 0;
  private boolean mFirst = true;

  @Override
  public Z next() {
    mFirst = !mFirst;
    if (!mFirst) {
      return Z.valueOf(mIndex);
    }
    while (mFib.compareTo(mLimit) < 0) {
      mFib = mFibonacci.next();
      ++mIndex;
    }
    mLimit = mLimit.multiply(10);
    return Z.valueOf(mIndex - 1);
  }
}
