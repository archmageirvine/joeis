package irvine.oeis.a320;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A320531 T(n,k) = n*k^(n - 1), k &gt; 0, with T(n,0) = A063524(n), square array read by antidiagonals upwards.
 * @author Gregory Morse
 */
public class A320531 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A320531() {
    super(0, 0, 0, 1, (n, k) -> {
      final Q value = (Z.valueOf(k).compareTo(Z.valueOf(0)) > 0) ? new Q(Z.valueOf(n)).multiply(new Q(Z.valueOf(k))
        .pow(Z.valueOf(n)
        .subtract(1).longValueExact())) : new Q((Z.valueOf(k).equals(Z.valueOf(0)) && Z.valueOf(n).equals(Z.valueOf(1))) ? Z.valueOf(1) : Z.valueOf(0));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
