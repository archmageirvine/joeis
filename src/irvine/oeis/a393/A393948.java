package irvine.oeis.a393;

import irvine.math.cr.SeriesEulerProduct;
import irvine.math.q.Q;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A393948 Decimal expansion of Product_{p prime} ((1-1/p)^2 * Product_{k&gt;=0} (1 + 2/p^(2^k))).
 * @author Gregory Morse
 */
public class A393948 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A393948() {
    super(0, new A393950().getCR().multiply(SeriesEulerProduct.product(k -> new Q((k & 1) == 0 ? 1 - k : k - 1))));
  }
}
