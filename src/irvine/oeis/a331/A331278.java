package irvine.oeis.a331;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.transform.GeometricPolynomialSum;
import irvine.oeis.triangle.SquareAntidiagonalArray;

/**
 * A331278 Array read by antidiagonals: A(n,k) is the number of nonnegative integer matrices with k distinct columns and any number of nonzero rows with column sums n and columns in decreasing lexicographic order.
 * @author Gregory Morse
 */
public class A331278 extends SquareAntidiagonalArray {

  /** Construct the sequence. */
  public A331278() {
    super(0, (n, k) -> k == 0 ? Z.ONE : GeometricPolynomialSum.sum((long) n * k,
      j -> Binomial.binomial(Binomial.binomial(j + n - 1, n), k)));
  }
}
