package irvine.oeis.a394;

import irvine.math.cr.SeriesEulerProduct;
import irvine.math.predicate.Predicates;
import irvine.math.q.Q;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A394428 Decimal expansion of Product_{p prime} ((1-1/p^2) * Sum_{k&gt;=0} 1/p^(2*k^2)).
 * @author Gregory Morse
 */
public class A394428 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A394428() {
    super(0, SeriesEulerProduct.product(k -> {
      if ((k & 1) != 0) {
        return Q.ZERO;
      }
      return new Q((Predicates.SQUARE.is(k / 2) ? 1 : 0) - (Predicates.SQUARE.is(k / 2 - 1) ? 1 : 0));
    }));
  }
}
