package irvine.oeis.a393;

import irvine.math.cr.RationalEulerProduct;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A393895 Decimal expansion of Product_{p prime} (1 - (p-1)/(p^3 + p^2 + p + 1)).
 * @author Gregory Morse
 */
public class A393895 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A393895() {
    super(0, RationalEulerProduct.product(2, new int[] {1, 1, 0, 2}, new int[] {1, 1, 1, 1}));
  }
}
