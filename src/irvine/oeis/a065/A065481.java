package irvine.oeis.a065;

import irvine.math.cr.RationalEulerProduct;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A065481 Decimal expansion of Product_{p prime} (1 - 1/(p^2-2)).
 * @author Gregory Morse
 */
public class A065481 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A065481() {
    super(0, RationalEulerProduct.product(2, new int[] {1, 0, -3}, new int[] {1, 0, -2}));
  }
}
