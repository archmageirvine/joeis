package irvine.oeis.a157;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.transform.InversePowerProduct;

/**
 * A157163 Product_{n&gt;=1} (1 + 2*a(n)*x^n) = Sum_{k&gt;=0} binomial(2*k, k)*x^k = 1/sqrt(1 - 4*x), with the central binomial numbers A000984(n).
 * @author Gregory Morse
 */
public class A157163 extends InversePowerProduct {

  /** Construct the sequence. */
  public A157163() {
    super(n -> Q.valueOf(Z.ONE.shiftLeft(2 * n - 1)), false, (n, q) -> integer(q.divide(2)));
  }
}
