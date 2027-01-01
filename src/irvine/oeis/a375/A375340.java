package irvine.oeis.a375;

import irvine.math.cr.SeriesEulerProduct;
import irvine.math.q.Q;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A375340 Decimal expansion of Sum_{p prime} ((2*p-1)/((p+1)*(p-1)^2)).
 * @author Gregory Morse
 */
public class A375340 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A375340() {
    super(1, SeriesEulerProduct.sum(k -> new Q(k / 2 + ((k & 1) == 0 ? 1 : 0), 2)).multiply(2));
  }
}
