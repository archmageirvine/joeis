package irvine.oeis.a229;

import irvine.math.q.Q;
import irvine.math.z.Binomial;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A229703 Decimal expansion of Sum_{k&gt;=1} (-1)^k/(k*binomial(4k,k)) (negated).
 * @author Gregory Morse
 */
public class A229703 extends RapidRationalSum {

  /** Construct the sequence. */
  public A229703() {
    super(0, 1, 1, k -> new Q((k & 1) == 1 ? 1 : -1, Binomial.binomial(4L * k, k).multiply(k)));
  }
}
