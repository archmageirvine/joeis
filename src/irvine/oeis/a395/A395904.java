package irvine.oeis.a395;

import irvine.math.cr.RationalEulerProduct;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A395904 Decimal expansion of (12/5)*A005596.
 * @author Gregory Morse
 */
public class A395904 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A395904() {
    super(0, RationalEulerProduct.product(2, new int[] {1, -1, -1}, new int[] {1, -1}).multiply(12).divide(5));
  }
}
