package irvine.oeis.a394;

import irvine.math.cr.RationalEulerProduct;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A394043 Decimal expansion of Product_{p prime} (1 - 1/(p^2*(p^2+p-1)^2)).
 * @author Gregory Morse
 */
public class A394043 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A394043() {
    super(0, RationalEulerProduct.product(2, new int[] {1, 2, -1, -2, 1, 0, -1}, new int[] {1, 2, -1, -2, 1}));
  }
}
