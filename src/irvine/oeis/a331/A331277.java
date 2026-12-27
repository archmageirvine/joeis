package irvine.oeis.a331;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.transform.GeometricPolynomialSum;
import irvine.oeis.triangle.SquareAntidiagonalArray;

/**
 * A331277 Array read by antidiagonals: A(n,k) is the number of binary matrices with k distinct columns and any number of nonzero rows with n ones in every column and columns in decreasing lexicographic order.
 * @author Gregory Morse
 */
public class A331277 extends SquareAntidiagonalArray {

  /** Construct the sequence. */
  public A331277() {
    super(0, (n, k) -> k == 0 ? Z.ONE : GeometricPolynomialSum.sum((long) n * k,
      j -> Binomial.binomial(Binomial.binomial(j, n), k)));
  }
}
