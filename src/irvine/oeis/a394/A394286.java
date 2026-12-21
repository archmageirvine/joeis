package irvine.oeis.a394;

import irvine.math.cr.RationalEulerProduct;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A394286 Decimal expansion of Product_{p prime} (1 - 2/(p^2*(p+1))).
 * @author Gregory Morse
 */
public class A394286 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A394286() {
    super(0, RationalEulerProduct.product(2, new int[] {1, 1, 0, -2}, new int[] {1, 1}));
  }
}
