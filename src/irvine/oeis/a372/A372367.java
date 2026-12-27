package irvine.oeis.a372;

import irvine.math.q.Q;
import irvine.oeis.cons.EulerAlternatingSum;

/**
 * A372367 Decimal expansion of Sum_{k&gt;=0} (-1)^k*(k+1) / (k^2+1).
 * @author Gregory Morse
 */
public class A372367 extends EulerAlternatingSum {

  /** Construct the sequence. */
  public A372367() {
    super(0, 0, k -> new Q(k + 1, k * k + 1));
  }
}
