package irvine.oeis.a393;

import irvine.math.cr.RationalEulerProduct;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A393897 Decimal expansion of Product_{p prime} (1 - (p-1)/(p^2*(p^3 + p^2 + p + 1))).
 * @author Gregory Morse
 */
public class A393897 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A393897() {
    super(0, RationalEulerProduct.product(2, new int[] {1, 1, 1, 1, -1, 1}, new int[] {1, 1, 1, 1}));
  }
}
