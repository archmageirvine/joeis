package irvine.oeis.a118;

import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTable;

/**
 * A118745 Triangle of coefficients, in increasing order of degree, of the denominator polynomials in Binet-type formulas for the n-step Fibonacci numbers.
 * @author Gregory Morse
 */
public class A118745 extends BoundedLambdaTable {

  /** Construct the sequence. */
  public A118745() {
    super(2, 2, 1, 1, n -> n, (n, k) -> Z.valueOf(k == 1 ? -1 : k == 2 ? 2 * (n - 1) : n - k - 1));
  }
}
