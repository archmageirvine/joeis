package irvine.oeis.a393;

import irvine.math.cr.RationalEulerProduct;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A393649 Decimal expansion of Product_{p prime} (1 - 1/p^2 + 1/p^6).
 * @author Gregory Morse
 */
public class A393649 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A393649() {
    super(0, RationalEulerProduct.product(2, new int[] {1, 0, -1, 0, 0, 0, 1}, new int[] {1}));
  }
}
