package irvine.oeis.a354;

import irvine.math.q.Q;
import irvine.oeis.transform.RationalInverseEulerTransform;

/**
 * A354117 Product_{n&gt;=1} 1 / (1 - x^n)^(a(n)/n!) = 1 + arctan(x).
 * @author Gregory Morse
 */
public class A354117 extends RationalInverseEulerTransform {

  /** Construct the sequence. */
  public A354117() {
    super(1, new Builder().prepend("").egf().fq(n -> (n & 1) == 0 ? Q.ZERO : new Q((n & 2) == 0 ? 1 : -1, n)));
  }
}
