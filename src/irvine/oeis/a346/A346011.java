package irvine.oeis.a346;

import irvine.math.cr.SeriesEulerProduct;
import irvine.math.q.Q;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A346011 Decimal expansion of Sum_{p prime} (1 - 1/(2*p) + (p - 1)*log(1 - 1/p)).
 * @author Gregory Morse
 */
public class A346011 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A346011() {
    super(-1, SeriesEulerProduct.sum(k -> new Q(1, (long) k * (k + 1))));
  }
}
