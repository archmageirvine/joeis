package irvine.oeis.a330;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.transform.GeometricPolynomialSum;
import irvine.oeis.triangle.SquareAntidiagonalArray;

/**
 * A330942 Array read by antidiagonals: A(n,k) is the number of binary matrices with k columns and any number of nonzero rows with n ones in every column and columns in nonincreasing lexicographic order.
 * @author Gregory Morse
 */
public class A330942 extends SquareAntidiagonalArray {

  /** Construct the sequence. */
  public A330942() {
    super(0, (n, k) -> k == 0 ? Z.ONE : GeometricPolynomialSum.sum((long) n * k,
      j -> Binomial.binomial(Binomial.binomial(j, n).add(k - 1), k)));
  }
}
