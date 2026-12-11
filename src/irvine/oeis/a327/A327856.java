package irvine.oeis.a327;

import irvine.math.polynomial.BinaryPolynomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A327856 The upper left triangular section of square array A091255, read by rows.
 * @author Gregory Morse
 */
public class A327856 extends LambdaTriangle {

  /** Construct the sequence. */
  public A327856() {
    super(1, 1, 1, (n, k) -> BinaryPolynomial.gcd(Z.valueOf(n), Z.valueOf(k)));
  }
}
