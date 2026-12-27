package irvine.oeis.a371;

import irvine.math.q.Q;
import irvine.oeis.cons.EulerAlternatingSum;

/**
 * A371804 Decimal expansion of Sum_{k&gt;=0} (-1)^k / (k^2 + k + 1).
 * @author Gregory Morse
 */
public class A371804 extends EulerAlternatingSum {

  /** Construct the sequence. */
  public A371804() {
    super(0, 0, k -> new Q(1, k * k + k + 1));
  }
}
