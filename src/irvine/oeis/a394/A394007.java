package irvine.oeis.a394;

import irvine.math.cr.RationalEulerProduct;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A394007 Decimal expansion of zeta(3)^2 * Product_{p prime} (1 - 1/p^2 - 2/p^3 + 2/p^4).
 * @author Gregory Morse
 */
public class A394007 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A394007() {
    super(0, RationalEulerProduct.product(2, new int[] {1, 2, 2}, new int[] {1, 2, 3, 2, 1}));
  }
}
