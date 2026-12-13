package irvine.oeis.a157;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.oeis.transform.InversePowerProduct;

/**
 * A157162 1/Product_{n&gt;=1} (1 - a(n)*x^n) = 1 + Sum_{k&gt;=1} F(k+1)*x^k = 1/(1-x-x^2), where F(n) = A000045(n) (Fibonacci numbers).
 * @author Gregory Morse
 */
public class A157162 extends InversePowerProduct {

  /** Construct the sequence. */
  public A157162() {
    super(n -> Q.valueOf(Functions.LUCAS.z(n)), true, (n, q) -> integer(q));
  }
}
