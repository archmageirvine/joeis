package irvine.oeis.a339;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.transform.DecimalDigitParity;

/**
 * A339091 a(1)=a(2)=1; thereafter if n is even, a(n) is the cumulative sum of the odd digits so far; and if n is odd, a(n) is the cumulative sum of the even digits so far.
 * @author Gregory Morse
 */
public class A339091 extends Sequence1 {

  private long mN = 0;
  private long mEvenSum = 0;
  private long mOddSum = 0;

  @Override
  public Z next() {
    final Z n = Z.valueOf(++mN <= 2 ? 1 : (mN & 1) == 0 ? mOddSum : mEvenSum);
    final long total = Functions.DIGIT_SUM.l(10, n);
    final long difference = DecimalDigitParity.sumDifference(n);
    mEvenSum += (total - difference) / 2;
    mOddSum += (total + difference) / 2;
    return n;
  }
}
