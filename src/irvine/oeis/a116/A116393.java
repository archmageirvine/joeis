package irvine.oeis.a116;

import irvine.math.cr.RationalEulerProduct;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A116393 Decimal expansion of Product(1 - 1/(p+1)^3), p prime &gt;= 2.
 * @author Gregory Morse
 */
public class A116393 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A116393() {
    super(0, RationalEulerProduct.product(2, new int[] {1, 3, 3}, new int[] {1, 3, 3, 1}));
  }
}
