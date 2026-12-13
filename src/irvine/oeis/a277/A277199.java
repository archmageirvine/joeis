package irvine.oeis.a277;

import irvine.math.polynomial.BinaryPolynomial;
import irvine.math.z.Z;
import irvine.oeis.a065.A065621;
import irvine.oeis.triangle.LambdaArray;

/**
 * A277199
 * @author Gregory Morse
 */
public class A277199 extends LambdaArray {

  private static final A065621 MULTIPLIERS = new A065621();

  static Z product(final int n, final int k) {
    return BinaryPolynomial.multiply(Z.valueOf(n), MULTIPLIERS.a(k));
  }

  /** Construct the sequence. */
  public A277199() {
    super(1, 1, 1, -1, A277199::product);
  }
}
