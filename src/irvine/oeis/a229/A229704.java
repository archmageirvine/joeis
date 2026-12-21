package irvine.oeis.a229;

import irvine.math.q.Q;
import irvine.math.z.Binomial;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A229704 Decimal expansion of Sum_{k&gt;=1} (-1)^k/(k*binomial(3k,k)) (negated).
 * @author Gregory Morse
 */
public class A229704 extends RapidRationalSum {

  /** Construct the sequence. */
  public A229704() {
    super(0, 1, 1, k -> new Q((k & 1) == 1 ? 1 : -1, Binomial.binomial(3L * k, k).multiply(k)));
  }
}
