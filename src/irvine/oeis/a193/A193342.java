package irvine.oeis.a193;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence0;

/**
 * A193342 E.g.f.: A(x) = G(x)*exp(-x/2)/x where G(x) satisfies: G(G(x)) = x*exp(G(x)), and A(x) = Sum_{n&gt;=0} a(n)*x^(2*n)/((2*n)!*4^n).
 * @author Gregory Morse
 */
public class A193342 extends Sequence0 {

  private final DirectSequence mG = DirectSequence.create(1, new A193341());
  private int mN = -1;

  @Override
  public Z next() {
    mN += 2;
    Z sum = Z.ZERO;
    for (int k = 1; k <= mN; ++k) {
      sum = sum.signedAdd((k & 1) == 1, Binomial.binomial(mN, k).multiply(mG.a(k)));
    }
    return sum.divide(mN);
  }
}
