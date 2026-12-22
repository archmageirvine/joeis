package irvine.oeis.a167;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A167040 Triangle T(n, k) = (n-k)^n * binomial(n, n-k) for n &lt; 2*k, k^n * binomial(n, k) for n &gt;= 2*k with T(n, 0) = T(n, n) = 1, read by rows.
 * @author Gregory Morse
 */
public class A167040 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A167040() {
    super(0, 0, 0, (n, k) ->
      (Z.valueOf(k).equals(Z.ZERO) || Z.valueOf(k).equals(Z.valueOf(n))) ? Z.ONE : ((Z.valueOf(n)
        .compareTo(Z.TWO.multiply(k)) >= 0) ? Z.valueOf(k).pow(n)
        .multiply(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k))) : Z.valueOf(n).subtract(k).pow(n)
        .multiply(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(n).subtract(k)))));
  }
}
