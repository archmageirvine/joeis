package irvine.oeis.a328;

import irvine.math.cr.RationalEulerProduct;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A328017 Decimal expansion of Product_{p prime} (1 - 7/p^3).
 * @author Gregory Morse
 */
public class A328017 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A328017() {
    super(-1, RationalEulerProduct.product(2, new int[] {1, 0, 0, -7}, new int[] {1}));
  }
}
