package irvine.oeis.a396;

import irvine.math.cr.RationalEulerProduct;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A396850 Decimal expansion of Product_{p prime &gt;2} 1+(2*p-1)/(p*(p-1)^2).
 * @author Gregory Morse
 */
public class A396850 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A396850() {
    super(1, RationalEulerProduct.product(3, new int[] {1, -2, 3, -1}, new int[] {1, -2, 1}));
  }
}
