package irvine.oeis.a402;

import irvine.math.cr.RationalEulerProduct;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A402535 Decimal expansion of (1/3) * Product_{p prime &gt;= 5} (1 - 2/p^2 + 1/p^3).
 * @author Gregory Morse
 */
public class A402535 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A402535() {
    super(0, RationalEulerProduct.product(5, new int[] {1, 0, -2, 1}, new int[] {1}).divide(3));
  }
}
