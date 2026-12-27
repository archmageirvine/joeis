package irvine.oeis.a299;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A299905 Array read by antidiagonals: T(n,k) = number of n X k lonesum decomposable (0,1) matrices of decomposition order 2.
 * @author Gregory Morse
 */
public class A299905 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A299905() {
    super(0, 0, 0, 1, (n, k) -> {
      final Q value = Rationals.SINGLETON.sum(2, Z.valueOf(k).min(Z.valueOf(n)).longValueExact(), j -> new Q(1, 2)
        .multiply(Z.valueOf(j).subtract(1)).multiply(Functions.FACTORIAL.z(j).square())
        .multiply(Functions.STIRLING2.z(Z.valueOf(k).add(1), Z.valueOf(j).add(1)))
        .multiply(Functions.STIRLING2.z(Z.valueOf(n).add(1), Z.valueOf(j).add(1))));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
