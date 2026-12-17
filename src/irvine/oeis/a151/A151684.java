package irvine.oeis.a151;

import irvine.math.z.Z;

/**
 * A151684 Let c(n) = x^(2^n-1)*(1-x^(2^n)), g(n) = 1 + x^(2^n-1) + x^(2^n), h(n) = Product_{i=1..n} g(i); then use g.f. (1+2*x) - Sum_{n&gt;=1} c(n)/h(n).
 * @author Gregory Morse
 */
public class A151684 extends A151676 {

  private int mN = -1;

  @Override
  public Z next() {
    final Z t = super.next();
    return ++mN == 0 ? Z.ONE.subtract(t) : mN == 1 ? Z.TWO.subtract(t) : t.negate();
  }
}
