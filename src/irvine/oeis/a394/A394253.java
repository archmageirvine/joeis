package irvine.oeis.a394;

import irvine.math.cr.RationalEulerProduct;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A394253 Decimal expansion of Product_{p prime} (1 + (p-1)/(p^2*(p+1))).
 * @author Gregory Morse
 */
public class A394253 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A394253() {
    super(1, RationalEulerProduct.product(2, new int[] {1, 1, 1, -1}, new int[] {1, 1}));
  }
}
