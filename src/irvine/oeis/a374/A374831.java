package irvine.oeis.a374;

import irvine.math.cr.RationalEulerProduct;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A374831 Decimal expansion of Product_{p prime} (1 - (1/(p*(p - 1)))*p^2/(p^2 + 1)).
 * @author Gregory Morse
 */
public class A374831 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A374831() {
    super(0, RationalEulerProduct.product(2, new int[] {1, -1, 0, -1}, new int[] {1, -1, 1, -1}));
  }
}
