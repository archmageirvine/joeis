package irvine.oeis.a387;

import irvine.math.cr.SeriesEulerProduct;
import irvine.math.q.Q;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A387506 Decimal expansion of Sum_{p prime} 1/p - log(1 + 1/p).
 * @author Gregory Morse
 */
public class A387506 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A387506() {
    super(0, SeriesEulerProduct.sum(k -> new Q((k & 1) == 0 ? 1 : -1, k)));
  }
}
