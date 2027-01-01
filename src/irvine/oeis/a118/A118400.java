package irvine.oeis.a118;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A118400 Triangle T, read by rows, where all columns of T are different and yet all columns of the matrix square T^2 (A118401) are equal; a signed version of triangle A087698.
 * @author Gregory Morse
 */
public class A118400 extends LambdaTriangle {

  /** Construct the sequence. */
  public A118400() {
    super(0, 0, 0, (n, k) -> n == 1 && k == 0 ? Z.ONE : Functions.BINOMIAL.z(n, k).subtract(k > 0 && k < n ? Functions.BINOMIAL.z(n - 2, k - 1).multiply2() : Z.ZERO).multiply((n & 1) == 0 ? 1 : -1));
  }
}
