package irvine.oeis.a170;

import irvine.math.q.Q;
import irvine.oeis.transform.InversePowerProduct;

/**
 * A170910 Write exp(-x) = Product_{n&gt;=1} (1 + g_n * x^n); a(n) = numerator(g_n).
 * @author Gregory Morse
 */
public class A170910 extends InversePowerProduct {

  /** Construct the sequence. */
  public A170910() {
    super(n -> n == 1 ? Q.NEG_ONE : Q.ZERO, false, (n, q) -> q.num());
  }
}
