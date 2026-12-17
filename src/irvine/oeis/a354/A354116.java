package irvine.oeis.a354;

import irvine.math.q.Q;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.transform.RationalInverseEulerTransform;

/**
 * A354116 Product_{n&gt;=1} 1 / (1 - x^n)^(a(n)/n!) = 1 + arcsinh(x).
 * @author Gregory Morse
 */
public class A354116 extends RationalInverseEulerTransform {

  /** Construct the sequence. */
  public A354116() {
    super(1, new Builder().prepend("").egf().fq(n -> (n & 1) == 0 ? Q.ZERO : new Q(Binomial.binomial(n - 1, (n - 1) / 2).multiply((n & 2) == 0 ? 1 : -1), Z.valueOf(n).shiftLeft(n - 1))));
  }
}
