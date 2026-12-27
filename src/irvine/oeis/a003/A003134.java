package irvine.oeis.a003;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a005.A005556;
import irvine.oeis.a005.A005763;
import irvine.oeis.a005.A005776;

/**
 * A003134 Orders of Weyl groups of type E_n.
 * @author Sean A. Irvine
 * @author Gregory Morse
 */
public class A003134 extends FiniteSequence {

  private static Z order(final FiniteSequence exponents) {
    Z product = Z.ONE;
    Z m;
    while ((m = exponents.next()) != null) {
      product = product.multiply(m.add(1));
    }
    return product;
  }

  /** Construct the sequence. */
  public A003134() {
    super(6, FINITE, order(new A005556()), order(new A005763()), order(new A005776()));
  }
}
