package irvine.oeis.a378;

import irvine.math.q.Q;
import irvine.math.z.Binomial;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A378807 Decimal expansion of Sum_{k&gt;=1} (-1)^k/binomial(4*k, k) (negated).
 * @author Gregory Morse
 */
public class A378807 extends RapidRationalSum {

  /** Construct the sequence. */
  public A378807() {
    super(0, 1, 1, k -> new Q((k & 1) == 1 ? 1 : -1, Binomial.binomial(4L * k, k)));
  }
}
