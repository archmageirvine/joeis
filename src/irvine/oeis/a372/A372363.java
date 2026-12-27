package irvine.oeis.a372;

import irvine.math.q.Q;
import irvine.oeis.cons.EulerAlternatingSum;

/**
 * A372363 Decimal expansion of Sum_{k&gt;=0} (-1)^k * k / (k^2+1).
 * @author Gregory Morse
 */
public class A372363 extends EulerAlternatingSum {

  /** Construct the sequence. */
  public A372363() {
    super(0, 0, k -> new Q(k, k * k + 1));
  }
}
