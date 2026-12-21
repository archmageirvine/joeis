package irvine.oeis.a393;

import irvine.math.cr.RationalEulerProduct;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A393894 Decimal expansion of Product_{p prime} (1 - (p-1)^2 * (p^2+1) / p^6).
 * @author Gregory Morse
 */
public class A393894 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A393894() {
    super(0, RationalEulerProduct.product(2, new int[] {1, 0, -1, 2, -2, 2, -1}, new int[] {1}));
  }
}
