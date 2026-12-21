package irvine.oeis.a374;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A374258 Square array: T(n,k) = ((3^(n+1) + 1)^(k-1) + 2)/3, read by descending antidiagonals.
 * @author Gregory Morse
 */
public class A374258 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A374258() {
    super(1, 1, 1, -1, (n, k) -> {
      final Q value = new Q(Z.valueOf(3).pow(Z.valueOf(n).add(1)).add(1).pow(Z.valueOf(k).subtract(1)).add(2), 3);
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
