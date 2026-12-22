package irvine.oeis.a355;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A355010 Array read by ascending antidiagonals: T(n, k) is the number of n-core partitions with k corners.
 * @author Gregory Morse
 */
public class A355010 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A355010() {
    super(2, 2, 1, 1, (n, k) -> {
      final Q value = Rationals.SINGLETON.sum(1, Z.valueOf(k).min(new Q(n, 2).floor()).longValueExact(),
        i -> new Q(Functions.BINOMIAL.z(Z.valueOf(k), Z.valueOf(i))
        .multiply(Functions.BINOMIAL.z(Z.valueOf(k), Z.valueOf(i).subtract(1)))
        .multiply(Functions.BINOMIAL.z(Z.valueOf(k).subtract(i).multiply(2).add(n), Z.valueOf(2)
        .multiply(k))), k));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
