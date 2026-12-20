package irvine.oeis.a147;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.oeis.transform.InversePowerProduct;

/**
 * A147542 Product_{n&gt;=1} (1 + a(n)*x^n) = Sum_{k&gt;=0} F(k+1)*x^k = 1/(1-x-x^2), where F(n) = A000045(n).
 * @author Gregory Morse
 */
public class A147542 extends InversePowerProduct {

  /** Construct the sequence. */
  public A147542() {
    super(n -> Q.valueOf(Functions.LUCAS.z(n)), false, (n, q) -> integer(q));
  }
}
