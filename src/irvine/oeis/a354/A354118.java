package irvine.oeis.a354;

import irvine.math.q.Q;
import irvine.oeis.transform.RationalInverseEulerTransform;

/**
 * A354118 Product_{n&gt;=1} 1 / (1 - x^n)^(a(n)/n!) = 1 + arctanh(x).
 * @author Gregory Morse
 */
public class A354118 extends RationalInverseEulerTransform {

  /** Construct the sequence. */
  public A354118() {
    super(1, new Builder().prepend("").egf().fq(n -> (n & 1) == 0 ? Q.ZERO : new Q(1, n)));
  }
}
