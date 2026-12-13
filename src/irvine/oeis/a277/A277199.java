package irvine.oeis.a277;

import irvine.math.polynomial.BinaryPolynomial;
import irvine.math.z.Z;
import irvine.oeis.a065.A065621;
import irvine.oeis.triangle.LambdaArray;

/**
 * A277199 Square array A(n,k) = A048720(n, A065621(k)), read by descending antidiagonals as A(1,1), A(1,2), A(2,1), A(1,3), A(2,2), A(3,1), etc.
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
