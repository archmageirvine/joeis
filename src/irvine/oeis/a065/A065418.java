package irvine.oeis.a065;

import irvine.math.cr.RationalEulerProduct;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A065418 Decimal expansion of Hardy-Littlewood constant Product_{p prime &gt;= 5} (1-(3*p-1)/(p-1)^3).
 * @author Gregory Morse
 */
public class A065418 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A065418() {
    super(0, RationalEulerProduct.product(5, new int[] {1, -3}, new int[] {1, -3, 3, -1}));
  }
}
