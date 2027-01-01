package irvine.oeis.a397;

import irvine.math.cr.SeriesEulerProduct;
import irvine.math.q.Q;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A397427 Decimal expansion of Sum_{p prime} p/((p+1)*(p^3-1)).
 * @author Gregory Morse
 */
public class A397427 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A397427() {
    super(0, SeriesEulerProduct.sum(k -> k < 3 || (k / 3 & 1) == 0 ? Q.ZERO : ((k & 1) == 1 ? Q.ONE : Q.NEG_ONE)));
  }
}
