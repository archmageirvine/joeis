package irvine.oeis.a261;

import irvine.math.q.Q;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A261852 Decimal expansion of the central binomial sum S(8), where S(k) = Sum_{n&gt;=1} 1/(n^k binomial(2n,n)).
 * @author Gregory Morse
 */
public class A261852 extends RapidRationalSum {

  /** Construct the sequence. */
  public A261852() {
    super(0, 1, 1, k -> new Q(1, Binomial.binomial(2L * k, k).multiply(Z.valueOf(k).pow(8))));
  }
}
