package irvine.oeis.a307;

import irvine.math.cr.RationalEulerProduct;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A307160 Decimal expansion of the constant c in the asymptotic formula for the partial sums of the bi-unitary divisors sum function, A307159(k) ~ c*k^2.
 * @author Gregory Morse
 */
public class A307160 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A307160() {
    super(0, RationalEulerProduct.product(2, new int[] {1, 1, 1, -1, 0, 1}, new int[] {1, 1, 0, -1, -1}).divide(2));
  }
}
