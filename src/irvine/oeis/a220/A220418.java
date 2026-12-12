package irvine.oeis.a220;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.transform.InversePowerProduct;

/**
 * A220418 Express 1 - x - x^2 - x^3 - x^4 - ... as product (1 + g(1)*x) * (1 + g(2)*x^2) *(1 + g(3)*x^3) * ... and use a(n) = - g(n).
 * @author Gregory Morse
 */
public class A220418 extends InversePowerProduct {

  /** Construct the sequence. */
  public A220418() {
    super(n -> Q.valueOf(Z.ONE.subtract(Z.ONE.shiftLeft(n))), false, (n, q) -> integer(q.negate()));
  }
}
