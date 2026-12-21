package irvine.oeis.a394;

import irvine.math.cr.RationalEulerProduct;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A394008 Decimal expansion of Product_{p prime} (1 - 4/p^3 + 3/p^4).
 * @author Gregory Morse
 */
public class A394008 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A394008() {
    super(0, RationalEulerProduct.product(2, new int[] {1, 0, 0, -4, 3}, new int[] {1}));
  }
}
