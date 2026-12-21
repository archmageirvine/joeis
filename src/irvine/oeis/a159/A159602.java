package irvine.oeis.a159;

import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * A159602 G.f.: A(x) = Sum_{n&gt;=0} log(1 + x/(1-2^n*x))^n/n!.
 * @author Gregory Morse
 */
public class A159602 extends A159322 {

  @Override
  protected Z ways(final int n, final int k) {
    return Binomial.binomial(n - 1, k - 1);
  }
}
