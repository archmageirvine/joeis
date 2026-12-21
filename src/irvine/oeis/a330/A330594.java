package irvine.oeis.a330;

import irvine.math.cr.RationalEulerProduct;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A330594 Decimal expansion of Product_{primes p} (1 + 1/p^2 - 2/p^3).
 * @author Gregory Morse
 */
public class A330594 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A330594() {
    super(1, RationalEulerProduct.product(2, new int[] {1, 0, 1, -2}, new int[] {1}));
  }
}
