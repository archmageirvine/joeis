package irvine.oeis.a065;

import irvine.math.cr.RationalEulerProduct;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A065473 Decimal expansion of the strongly carefree constant: Product_{p prime} (1 - (3*p-2)/(p^3)).
 * @author Gregory Morse
 */
public class A065473 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A065473() {
    super(0, RationalEulerProduct.product(2, new int[] {1, 0, -3, 2}, new int[] {1}));
  }
}
