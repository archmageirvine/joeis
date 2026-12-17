package irvine.oeis.a352;

import irvine.math.q.Q;
import irvine.oeis.transform.RationalInverseEulerTransform;

/**
 * A352691 Product_{n&gt;=1} 1 / (1 - x^n)^(a(n)/n!) = 1 + log(1 + x).
 * @author Gregory Morse
 */
public class A352691 extends RationalInverseEulerTransform {

  /** Construct the sequence. */
  public A352691() {
    super(1, new Builder().prepend("").egf().fq(n -> new Q((n & 1) == 0 ? -1 : 1, n)));
  }
}
