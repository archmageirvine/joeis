package irvine.oeis.a170;

import irvine.math.q.Q;
import irvine.oeis.transform.InversePowerProduct;

/**
 * A170911 Write exp(-x) = Product_{n&gt;=1} (1 + g_n x^n); a(n) = denominator(g_n).
 * @author Gregory Morse
 */
public class A170911 extends InversePowerProduct {

  /** Construct the sequence. */
  public A170911() {
    super(n -> n == 1 ? Q.NEG_ONE : Q.ZERO, false, (n, q) -> q.den());
  }
}
