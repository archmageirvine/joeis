package irvine.oeis.a065;

import irvine.math.cr.RationalEulerProduct;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A065478 Decimal expansion of Stephens' constant: Product_{p prime} (1 - p/(p^3-1)).
 * @author Gregory Morse
 */
public class A065478 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A065478() {
    super(0, RationalEulerProduct.product(2, new int[] {1, 0, -1, -1}, new int[] {1, 0, 0, -1}));
  }
}
