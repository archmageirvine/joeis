package irvine.oeis.a374;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.base.ZeckendorfQuotient;

/**
 * A374962 Numbers k such that the number of terms in the Zeckendorf representation of 2^k equals the binary weight of Fibonacci(k).
 * @author Gregory Morse
 */
public class A374962 extends Sequence1 {

  private Z mPower = Z.ONE;
  private long mN = 0;

  @Override
  public Z next() {
    do {
      mPower = mPower.multiply2();
      ++mN;
    } while (ZeckendorfQuotient.weightOf(mPower).intValueExact() != Functions.FIBONACCI.z(mN).bitCount());
    return Z.valueOf(mN);
  }
}
