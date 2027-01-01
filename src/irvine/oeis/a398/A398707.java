package irvine.oeis.a398;

import irvine.math.cr.SeriesEulerProduct;
import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A398707 Decimal expansion of Sum_{p prime, k &gt;= 1} 1/(p^k*(p^k+1)).
 * @author Gregory Morse
 */
public class A398707 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A398707() {
    super(0, SeriesEulerProduct.sum(k -> new Q(1 - Functions.SIGMA0.l(k) + ((k & 1) == 0 ? 2 * Functions.SIGMA0.l(k / 2) : 0))));
  }
}
