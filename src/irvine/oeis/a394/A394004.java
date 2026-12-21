package irvine.oeis.a394;

import irvine.math.cr.RationalEulerProduct;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A394004 Decimal expansion of zeta(2)^2 * Product_{p prime} (1 - 5/p^2 + 6/p^3 - 1/p^4 - 2/p^5 + 1/p^6).
 * @author Gregory Morse
 */
public class A394004 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A394004() {
    super(0, RationalEulerProduct.product(2, new int[] {1, 2, -2, 0, 1}, new int[] {1, 2, 1}));
  }
}
