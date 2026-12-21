package irvine.oeis.a394;

import irvine.math.cr.RationalEulerProduct;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A394044 Decimal expansion of Product_{p prime} (1 - 2/p^2 + 2/p^3 - 1/p^4).
 * @author Gregory Morse
 */
public class A394044 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A394044() {
    super(0, RationalEulerProduct.product(2, new int[] {1, 0, -2, 2, -1}, new int[] {1}));
  }
}
