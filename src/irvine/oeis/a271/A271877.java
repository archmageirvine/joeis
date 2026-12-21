package irvine.oeis.a271;

import irvine.math.cr.RationalEulerProduct;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A271877 Decimal expansion of Matthews' constant C_4, an analog of Artin's constant for primitive roots.
 * @author Gregory Morse
 */
public class A271877 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A271877() {
    super(0, RationalEulerProduct.product(2, new int[] {1, -1, -4, 6, -4, 1}, new int[] {1, -1}));
  }
}
