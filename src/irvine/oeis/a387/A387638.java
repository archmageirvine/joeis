package irvine.oeis.a387;

import irvine.math.q.Q;
import irvine.oeis.cons.EulerAlternatingSum;

/**
 * A387638 Decimal expansion of Sum_{n&gt;=0} (-1)^n/((4*n+1)^2*(4*n+3)^2).
 * @author Gregory Morse
 */
public class A387638 extends EulerAlternatingSum {

  /** Construct the sequence. */
  public A387638() {
    super(0, 0, k -> new Q(1, 4 * k + 1).divide(4 * k + 3).square());
  }
}
