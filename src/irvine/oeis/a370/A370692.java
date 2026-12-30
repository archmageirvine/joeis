package irvine.oeis.a370;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A370692 Square array read by upward antidiagonals: T(n, k) = numerator( 2*k!*(-2)^k*Sum_{m=1..n}( 1/(2*m-1)^(k+1) ) ).
 * @author Gregory Morse
 */
public class A370692 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A370692() {
    super(0, 0, 0, 1, (n, k) -> {
      Q sum = Q.ZERO;
      for (int j = 1; j <= n; ++j) {
        sum = sum.add(new Q(1, Z.valueOf(2L * j - 1).pow(k + 1)));
      }
      return sum.multiply(Functions.FACTORIAL.z(k)).multiply(Z.valueOf(-2).pow(k)).multiply(2).num();
    });
  }
}
