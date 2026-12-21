package irvine.oeis.a394;

import irvine.math.cr.RationalEulerProduct;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A394336 Decimal expansion of Product_{p prime} (1 + 1/(p^6 - p^4)).
 * @author Gregory Morse
 */
public class A394336 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A394336() {
    super(1, RationalEulerProduct.product(2, new int[] {1, 0, -1, 0, 0, 0, 1}, new int[] {1, 0, -1}));
  }
}
