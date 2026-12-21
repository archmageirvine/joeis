package irvine.oeis.a393;

import irvine.math.cr.RationalEulerProduct;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A393893 Decimal expansion of Product_{p prime} (1 - (p-1)^2/p^4).
 * @author Gregory Morse
 */
public class A393893 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A393893() {
    super(0, RationalEulerProduct.product(2, new int[] {1, 0, -1, 2, -1}, new int[] {1}));
  }
}
