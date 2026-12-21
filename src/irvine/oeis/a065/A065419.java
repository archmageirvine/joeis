package irvine.oeis.a065;

import irvine.math.cr.RationalEulerProduct;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A065419 Decimal expansion of Hardy-Littlewood constant Product_{p prime &gt;= 5} (1-(6*p^2-4*p+1)/(p-1)^4).
 * @author Gregory Morse
 */
public class A065419 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A065419() {
    super(0, RationalEulerProduct.product(5, new int[] {1, -4}, new int[] {1, -4, 6, -4, 1}));
  }
}
