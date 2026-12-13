package irvine.oeis.a277;

import irvine.math.polynomial.BinaryPolynomial;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a065.A065621;

/**
 * A277699 Main diagonal of A277320: a(n) = A048720(n, A065621(n)).
 * @author Gregory Morse
 */
public class A277699 extends LambdaSequence {

  private static final A065621 MULTIPLIERS = new A065621();

  /**
   * Return the diagonal product.
   * @param n the argument
   * @return the carryless product
   */
  public static Z product(final Z n) {
    return BinaryPolynomial.multiply(n, MULTIPLIERS.a(n));
  }

  private static Z product(final long n) {
    return product(Z.valueOf(n));
  }

  /** Construct the sequence. */
  public A277699() {
    super(1, A277699::product);
  }
}
