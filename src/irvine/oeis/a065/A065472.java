package irvine.oeis.a065;

import irvine.math.cr.RationalEulerProduct;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A065472 Decimal expansion of Product_{p prime} (1 - 1/(p+1)^2).
 * @author Gregory Morse
 */
public class A065472 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A065472() {
    super(0, RationalEulerProduct.product(2, new int[] {1, 2}, new int[] {1, 2, 1}));
  }
}
