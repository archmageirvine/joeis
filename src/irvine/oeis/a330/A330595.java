package irvine.oeis.a330;

import irvine.math.cr.RationalEulerProduct;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A330595 Decimal expansion of Product_{primes p} (1 + 1/p^2 + 1/p^3).
 * @author Gregory Morse
 */
public class A330595 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A330595() {
    super(1, RationalEulerProduct.product(2, new int[] {1, 0, 1, 1}, new int[] {1}));
  }
}
