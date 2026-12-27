package irvine.oeis.a390;

import irvine.math.q.Q;
import irvine.oeis.cons.EulerAlternatingSum;

/**
 * A390263 Decimal expansion of Sum_{k&gt;=1} (-1)^(k+1) * (1/(4*k-3)^6 + 1/(4*k-1)^6).
 * @author Gregory Morse
 */
public class A390263 extends EulerAlternatingSum {

  /** Construct the sequence. */
  public A390263() {
    super(1, 1, k -> new Q(1, 4 * k - 3).pow(6).add(new Q(1, 4 * k - 1).pow(6)));
  }
}
