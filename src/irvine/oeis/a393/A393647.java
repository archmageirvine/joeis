package irvine.oeis.a393;

import irvine.math.cr.RationalEulerProduct;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A393647 Decimal expansion of Product_{p prime} (1 - 1/p^2 + 1/(1 + p^2)).
 * @author Gregory Morse
 */
public class A393647 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A393647() {
    super(0, RationalEulerProduct.product(2, new int[] {1, 0, 1, 0, -1}, new int[] {1, 0, 1}));
  }
}
