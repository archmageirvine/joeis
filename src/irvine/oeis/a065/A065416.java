package irvine.oeis.a065;

import irvine.math.cr.RationalEulerProduct;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A065416 Decimal expansion of Product_{p prime} (1-1/(p^5-p^4)).
 * @author Gregory Morse
 */
public class A065416 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A065416() {
    super(0, RationalEulerProduct.product(2, new int[] {1, -1, 0, 0, 0, -1}, new int[] {1, -1}));
  }
}
