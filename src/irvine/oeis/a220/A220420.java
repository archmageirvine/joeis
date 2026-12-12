package irvine.oeis.a220;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.oeis.transform.InversePowerProduct;

/**
 * A220420 Express the Sum_{n&gt;=0} p(n)*x^n, where p(n) is the partition function, as a product Product_{k&gt;=1} (1 + a(k)*x^k).
 * @author Gregory Morse
 */
public class A220420 extends InversePowerProduct {

  /** Construct the sequence. */
  public A220420() {
    super(n -> Q.valueOf(Functions.SIGMA1.z(n)), false, (n, q) -> integer(q));
  }
}
