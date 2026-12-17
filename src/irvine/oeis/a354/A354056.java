package irvine.oeis.a354;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.oeis.transform.RationalInverseEulerTransform;

/**
 * A354056 Product_{n&gt;=1} 1 / (1 - x^n)^(a(n)/n!) = 1 + sinh(x).
 * @author Gregory Morse
 */
public class A354056 extends RationalInverseEulerTransform {

  /** Construct the sequence. */
  public A354056() {
    super(1, new Builder().prepend("").egf().fq(n -> (n & 1) == 0 ? Q.ZERO : new Q(1, Functions.FACTORIAL.z(n))));
  }
}
