package irvine.oeis.a394;

import irvine.math.cr.RationalEulerProduct;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A394041 Decimal expansion of Product_{p prime} (1 - 1/(1 + p + p^2)^2).
 * @author Gregory Morse
 */
public class A394041 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A394041() {
    super(0, RationalEulerProduct.product(2, new int[] {1, 2, 3, 2}, new int[] {1, 2, 3, 2, 1}));
  }
}
