package irvine.oeis.a271;

import irvine.math.cr.RationalEulerProduct;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A271869 Decimal expansion of Matthews' constant C_3, an analog of Artin's constant for primitive roots.
 * @author Gregory Morse
 */
public class A271869 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A271869() {
    super(0, RationalEulerProduct.product(2, new int[] {1, -1, -3, 3, -1}, new int[] {1, -1}));
  }
}
