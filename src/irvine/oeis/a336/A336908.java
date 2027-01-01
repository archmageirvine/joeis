package irvine.oeis.a336;

import irvine.math.cr.SeriesEulerProduct;
import irvine.math.q.Q;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A336908 Decimal expansion of Sum_{p prime} (p^2 + p - 1)/(p^2 *(p - 1)^2).
 * @author Gregory Morse
 */
public class A336908 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A336908() {
    super(1, SeriesEulerProduct.sum(k -> new Q(k == 2 ? 1 : k, 2)).multiply(2));
  }
}
