package irvine.oeis.a341;

import irvine.math.cr.RationalEulerProduct;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A341748 Decimal expansion of zeta(3) * Product_{p prime} (1 - 3/p^2 + 2/p^3 - 1/p^4 + 2/p^5 - 1/p^6).
 * @author Gregory Morse
 */
public class A341748 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A341748() {
    super(0, RationalEulerProduct.product(2, new int[] {1, 1, -2, 0, -1, 1}, new int[] {1, 1, 1}));
  }
}
