package irvine.oeis.a255;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.SquareAntidiagonalArray;

/**
 * A255483 Infinite square array read by antidiagonals downwards: T(0,m) = prime(m), m &gt;= 1; for n &gt;= 1, T(n,m) = T(n-1,m)*T(n-1,m+1)/gcd(T(n-1,m), T(n-1,m+1))^2, m &gt;= 1.
 * @author Gregory Morse
 */
public class A255483 extends SquareAntidiagonalArray {

  /** Construct the sequence. */
  public A255483() {
    super(0, (n, col) -> {
      final int m = col + 1;
      // The recurrence adds prime exponents modulo two. Lucas gives
      // the odd binomial coefficients as the submasks of n.
      Z product = Functions.PRIME.z(m);
      for (int k = n; k != 0; k = (k - 1) & n) {
        product = product.multiply(Functions.PRIME.z(m + k));
      }
      return product;
    });
  }
}
