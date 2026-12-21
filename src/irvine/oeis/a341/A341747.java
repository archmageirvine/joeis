package irvine.oeis.a341;

import irvine.math.cr.RationalEulerProduct;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A341747 Decimal expansion of zeta(3) * zeta(4) * Product_{p prime} (1 + 1/p^2 - 2/p^3 - 2/p^5 + 2/p^6).
 * @author Gregory Morse
 */
public class A341747 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A341747() {
    super(1, RationalEulerProduct.product(2, new int[] {1, 1, 2, 0, 0, -2}, new int[] {1, 1, 1, 0, -1, -1, -1}));
  }
}
