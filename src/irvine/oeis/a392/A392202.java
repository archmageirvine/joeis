package irvine.oeis.a392;

import irvine.math.cr.RationalEulerProduct;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A392202 Decimal expansion of Product_{p prime &gt;= 3} ((p - 1)^2 + 1)/((p - 1)^2 - 1).
 * @author Gregory Morse
 */
public class A392202 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A392202() {
    super(1, RationalEulerProduct.product(3, new int[] {1, -2, 2}, new int[] {1, -2}));
  }
}
