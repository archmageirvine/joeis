package irvine.oeis.a290;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.transform.InversePowerProduct;

/**
 * A290261 Write 1 - x/(1-x) as an inverse power product 1/(1 + a(1)*x) * 1/(1 + a(2)*x^2) * 1/(1 + a(3)*x^3) * 1/(1 + a(4)*x^4) * ...
 * @author Gregory Morse
 */
public class A290261 extends InversePowerProduct {

  /** Construct the sequence. */
  public A290261() {
    super(n -> Q.valueOf(Z.ONE.subtract(Z.ONE.shiftLeft(n))), true, (n, q) -> integer(q.negate()));
  }
}
