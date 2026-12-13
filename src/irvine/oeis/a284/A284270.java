package irvine.oeis.a284;

import irvine.math.polynomial.BinaryPolynomial;
import irvine.math.z.Z;
import irvine.oeis.a065.A065621;
import irvine.oeis.triangle.LambdaArray;

/**
 * A284270 Square array A(r,c) = A048720(A065621(r), c) mod r, read by descending antidiagonals as A(1,1), A(1,2), A(2,1), A(1,3), A(2,2), A(3,1), etc.
 * @author Gregory Morse
 */
public class A284270 extends LambdaArray {

  private static final A065621 MULTIPLIERS = new A065621();

  /** Construct the sequence. */
  public A284270() {
    super(1, 1, 1, -1, (n, k) -> BinaryPolynomial.multiply(MULTIPLIERS.a(n), Z.valueOf(k)).mod(Z.valueOf(n)));
  }
}
