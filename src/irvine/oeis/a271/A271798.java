package irvine.oeis.a271;

import irvine.math.cr.RationalEulerProduct;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A271798 Decimal expansion of Matthews' constant C_2, an analog of Artin's constant for primitive roots.
 * @author Gregory Morse
 */
public class A271798 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A271798() {
    super(0, RationalEulerProduct.product(2, new int[] {1, -1, -2, 1}, new int[] {1, -1}));
  }
}
