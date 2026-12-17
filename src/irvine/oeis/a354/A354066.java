package irvine.oeis.a354;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.oeis.Sequence;
import irvine.oeis.a000.A000182;
import irvine.oeis.transform.RationalInverseEulerTransform;

/**
 * A354066 Product_{n&gt;=1} 1 / (1 - x^n)^(a(n)/n!) = 1 + tanh(x).
 * @author Gregory Morse
 */
public class A354066 extends RationalInverseEulerTransform {

  private A354066(final Sequence tan) {
    super(1, new Builder().prepend("").egf().fq(n -> (n & 1) == 0 ? Q.ZERO : new Q(tan.next().multiply((n & 2) == 0 ? 1 : -1), Functions.FACTORIAL.z(n))));
  }

  /** Construct the sequence. */
  public A354066() {
    this(new A000182());
  }
}
