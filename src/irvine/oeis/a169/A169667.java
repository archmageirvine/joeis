package irvine.oeis.a169;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A169667 The classical Lie superfactorial of types E6, E7, E8.
 * @author Georg Fischer, Gregory Morse
 */
public class A169667 extends FiniteSequence {

  private static Z product(final int... exponents) {
    Z product = Z.ONE;
    for (final int e : exponents) {
      product = product.multiply(Functions.FACTORIAL.z(e));
    }
    return product;
  }

  /** Construct the sequence. */
  public A169667() {
    super(1, FINITE, new Z[0]);
    // Exponents of the exceptional Weyl groups E6, E7 and E8.
    add(product(1, 4, 5, 7, 8, 11));
    add(product(1, 5, 7, 9, 11, 13, 17));
    add(product(1, 7, 11, 13, 17, 19, 23, 29));
  }
}
