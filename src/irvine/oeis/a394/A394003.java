package irvine.oeis.a394;

import irvine.math.cr.RationalEulerProduct;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A394003 Decimal expansion of (1/zeta(2)) * Product_{p prime} (1 + (2*p-1)/(p^2+p-1)^2).
 * @author Gregory Morse
 */
public class A394003 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A394003() {
    super(0, RationalEulerProduct.product(2, new int[] {1, 2, -2, -2, 1}, new int[] {1, 2, -1, -2, 1}));
  }
}
