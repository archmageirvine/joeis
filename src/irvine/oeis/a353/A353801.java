package irvine.oeis.a353;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a049.A049559;
import irvine.oeis.a187.A187730;

/**
 * A353801 a(n) = A049559(n) / A187730(n), where A049559(n) and A187730(n) are the greatest common divisors between Euler phi(n) and n-1, and between Carmichael lambda(n) and n-1, respectively.
 * @author Gregory Morse
 */
public class A353801 extends Sequence1 {
  private final A049559 mPhiGcd = new A049559();
  private final A187730 mLambdaGcd = new A187730();

  @Override
  public Z next() {
    return mPhiGcd.next().divide(mLambdaGcd.next());
  }
}
