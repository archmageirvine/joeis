package irvine.oeis.a225;

import irvine.math.q.Q;
import irvine.math.z.Binomial;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A225848 Decimal expansion of sum_{n&gt;=1} 1/(n*binomial(5*n,n)).
 * @author Gregory Morse
 */
public class A225848 extends RapidRationalSum {

  /** Construct the sequence. */
  public A225848() {
    super(0, 1, 1, k -> new Q(1, Binomial.binomial(5L * k, k).multiply(k)));
  }
}
