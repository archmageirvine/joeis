package irvine.oeis.a394;

import irvine.math.cr.RationalEulerProduct;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A394042 Decimal expansion of Product_{p prime} (1 - 2/p^3 - 1/p^4 + 2/p^5).
 * @author Gregory Morse
 */
public class A394042 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A394042() {
    super(0, RationalEulerProduct.product(2, new int[] {1, 0, 0, -2, -1, 2}, new int[] {1}));
  }
}
