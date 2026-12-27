package irvine.oeis.a061;

import irvine.math.cr.RationalEulerProduct;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A061642 Decimal expansion of Hardy-Littlewood constant for prime quadruples.
 * @author Gregory Morse
 */
public class A061642 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A061642() {
    super(1, RationalEulerProduct.product(5, new int[] {1, -4}, new int[] {1, -4, 6, -4, 1}).multiply(27).divide(2));
  }
}
