package irvine.oeis.a335;

import irvine.math.cr.RationalEulerProduct;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A335204 Decimal expansion of Product_{p = prime} (1 + 6/p^2).
 * @author Gregory Morse
 */
public class A335204 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A335204() {
    super(1, RationalEulerProduct.product(2, new int[] {1, 0, 6}, new int[] {1}));
  }
}
