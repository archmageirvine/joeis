package irvine.oeis.a393;

import irvine.math.cr.RationalEulerProduct;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A393896 Decimal expansion of Product_{p prime} ((p^5 + p^4 + 2*p^2 + 2)/(p^5 + p^4 + p^3 + p^2 + p + 1)).
 * @author Gregory Morse
 */
public class A393896 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A393896() {
    super(0, RationalEulerProduct.product(2, new int[] {1, 1, 0, 2, 0, 2}, new int[] {1, 1, 1, 1, 1, 1}));
  }
}
