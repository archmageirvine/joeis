package irvine.oeis.a331;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.transform.GeometricPolynomialSum;
import irvine.oeis.triangle.SquareAntidiagonalArray;

/**
 * A331315 Array read by antidiagonals: A(n,k) is the number of nonnegative integer matrices with k columns and any number of nonzero rows with column sums n and columns in nonincreasing lexicographic order.
 * @author Gregory Morse
 */
public class A331315 extends SquareAntidiagonalArray {

  /** Construct the sequence. */
  public A331315() {
    super(0, (n, k) -> k == 0 ? Z.ONE : GeometricPolynomialSum.sum((long) n * k,
      j -> Binomial.binomial(Binomial.binomial(j + n - 1, n).add(k - 1), k)));
  }
}
