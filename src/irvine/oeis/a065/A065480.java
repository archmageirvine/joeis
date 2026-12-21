package irvine.oeis.a065;

import irvine.math.cr.RationalEulerProduct;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A065480 Decimal expansion of Product_{p prime} (1 - 1/(p^2+p-1)).
 * @author Gregory Morse
 */
public class A065480 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A065480() {
    super(0, RationalEulerProduct.product(2, new int[] {1, 1, -2}, new int[] {1, 1, -1}));
  }
}
