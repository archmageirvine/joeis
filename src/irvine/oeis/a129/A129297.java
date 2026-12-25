package irvine.oeis.a129;

import irvine.math.z.Z;
import irvine.oeis.a014.A014574;

/**
 * A129297 Nonnegative integers m such that m^2-1 has no divisors d with 1&lt;d&lt;m-1.
 * @author Gregory Morse
 */
public class A129297 extends A014574 {

  private int mN = 0;

  @Override
  public Z next() {
    // From 4 onward, both n-1 and n+1 must be prime.
    if (mN < 4) {
      return Z.valueOf(mN++);
    }
    return super.next();
  }
}
