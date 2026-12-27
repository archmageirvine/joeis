package irvine.oeis.a372;

import irvine.math.q.Q;
import irvine.oeis.cons.EulerAlternatingSum;

/**
 * A372364 Decimal expansion of Sum_{k&gt;=0} (-1)^k * k / (k^2+2).
 * @author Gregory Morse
 */
public class A372364 extends EulerAlternatingSum {

  /** Construct the sequence. */
  public A372364() {
    super(0, 0, k -> new Q(k, k * k + 2));
  }
}
