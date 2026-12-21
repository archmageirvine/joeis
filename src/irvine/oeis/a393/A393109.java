package irvine.oeis.a393;

import irvine.math.cr.RationalEulerProduct;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A393109 Decimal expansion of Product_{p prime} (1 - 1/p^2 + 2/p^3 - 4/p^4 + 2/p^5 + 2/p^6 - 4/p^7 + 2/p^8).
 * @author Gregory Morse
 */
public class A393109 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A393109() {
    super(0, RationalEulerProduct.product(2, new int[] {1, 0, -1, 2, -4, 2, 2, -4, 2}, new int[] {1}));
  }
}
