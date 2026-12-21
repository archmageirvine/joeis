package irvine.oeis.a394;

import irvine.math.cr.RationalEulerProduct;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A394287 Decimal expansion of Product_{p prime} (1 - 2*p/(p^2+p+1)^2).
 * @author Gregory Morse
 */
public class A394287 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A394287() {
    super(0, RationalEulerProduct.product(2, new int[] {1, 2, 3, 0, 1}, new int[] {1, 2, 3, 2, 1}));
  }
}
