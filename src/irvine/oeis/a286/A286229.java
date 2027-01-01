package irvine.oeis.a286;

import irvine.math.cr.SeriesEulerProduct;
import irvine.math.q.Q;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A286229 Decimal expansion of Sum_{p prime} 1/(p^3 - 1).
 * @author Gregory Morse
 */
public class A286229 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A286229() {
    super(0, SeriesEulerProduct.sum(k -> k % 3 == 0 ? Q.ONE : Q.ZERO));
  }
}
