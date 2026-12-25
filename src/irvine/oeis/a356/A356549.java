package irvine.oeis.a356;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A356549 a(n) is the number of divisors of 10^n whose first digit is 1.
 * @author Gregory Morse
 */
public class A356549 extends Sequence0 {

  private Z mTwo = Z.ONE;
  private Z mFive = Z.ONE;
  private Z mCount = Z.ONE;
  private long mIncrement = 1;

  @Override
  public Z next() {
    final Z result = mCount;
    mTwo = mTwo.multiply2();
    mFive = mFive.multiply(5);
    // Cancel common powers of 10: only pure powers of 2 or 5 determine the first digit.
    if (mTwo.toString().charAt(0) == '1') {
      ++mIncrement;
    }
    if (mFive.toString().charAt(0) == '1') {
      ++mIncrement;
    }
    mCount = mCount.add(mIncrement);
    return result;
  }
}
