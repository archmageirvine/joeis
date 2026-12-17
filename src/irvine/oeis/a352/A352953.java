package irvine.oeis.a352;

import irvine.math.q.Q;
import irvine.oeis.transform.RationalInverseEulerTransform;

/**
 * A352953 Product_{n&gt;=1} 1 / (1 - x^n)^(a(n)/n!) = 1 - log(1 - x).
 * @author Gregory Morse
 */
public class A352953 extends RationalInverseEulerTransform {

  /** Construct the sequence. */
  public A352953() {
    super(1, new Builder().prepend("").egf().fq(n -> new Q(1, n)));
  }
}
