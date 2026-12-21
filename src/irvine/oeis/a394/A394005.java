package irvine.oeis.a394;

import irvine.math.cr.RationalEulerProduct;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A394005 Decimal expansion of Product_{p prime} (1 - (2*p^3 + p - 1)/(p^2 * (p^3 + p^2 + p + 1))).
 * @author Gregory Morse
 */
public class A394005 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A394005() {
    super(0, RationalEulerProduct.product(2, new int[] {1, 1, -1, 1, -1, 1}, new int[] {1, 1, 1, 1}));
  }
}
