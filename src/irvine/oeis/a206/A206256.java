package irvine.oeis.a206;

import irvine.math.cr.RationalEulerProduct;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A206256 Decimal expansion of Product_{p prime} (1 - 3/p^2).
 * @author Gregory Morse
 */
public class A206256 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A206256() {
    super(0, RationalEulerProduct.product(2, new int[] {1, 0, -3}, new int[] {1}));
  }
}
