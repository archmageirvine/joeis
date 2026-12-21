package irvine.oeis.a277;

import irvine.math.z.Z;
import irvine.oeis.a159.A159603;

/**
 * A277035 G.f.: Sum_{n&gt;=0} log(1 + Sum_{k&gt;=1} k^n * 2^(n*k) * x^k )^n / n!, a power series in x with integer coefficients.
 * @author Gregory Morse
 */
public class A277035 extends A159603 {

  @Override
  protected Z scale(final int n) {
    return Z.ONE.shiftLeft(n);
  }
}
