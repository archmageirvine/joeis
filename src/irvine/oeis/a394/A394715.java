package irvine.oeis.a394;

import irvine.math.cr.SeriesEulerProduct;
import irvine.math.cr.Zeta;
import irvine.math.q.Q;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A394715 Decimal expansion of (1/zeta(4)) * Sum_{p prime} 1/(p^4-1).
 * @author Gregory Morse
 */
public class A394715 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A394715() {
    super(0, SeriesEulerProduct.sum(k -> k % 4 == 0 ? Q.ONE : Q.ZERO).divide(Zeta.zeta(4)));
  }
}
