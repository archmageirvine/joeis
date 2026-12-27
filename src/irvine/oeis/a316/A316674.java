package irvine.oeis.a316;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.transform.GeometricPolynomialSum;
import irvine.oeis.triangle.SquareAntidiagonalArray;

/**
 * A316674 Number A(n,k) of paths from {0}^k to {n}^k that always move closer to {n}^k; square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals.
 * @author Gregory Morse
 */
public class A316674 extends SquareAntidiagonalArray {

  /** Construct the sequence. */
  public A316674() {
    super(0, (n, k) -> k == 0 ? Z.ONE : GeometricPolynomialSum.sum((long) n * k,
      j -> Binomial.binomial(j + n - 1, n).pow(k)));
  }
}
