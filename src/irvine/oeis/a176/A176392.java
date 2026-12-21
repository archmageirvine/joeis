package irvine.oeis.a176;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A176392 Triangle read by rows: T(n,k) = 2 - (1 + k)^k + (1 + n)^n - (1 - k + n)^(n - k).
 * @author Gregory Morse
 */
public class A176392 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A176392() {
    super(0, 0, 0, (n, k) -> {
      final Q value = new Q(Z.valueOf(2).subtract(Z.valueOf(1).add(k).pow(k)).add(Z.valueOf(1).add(n).pow(n)))
        .subtract(new Q(Z.valueOf(1).subtract(k).add(n)).pow(Z.valueOf(n).subtract(k).longValueExact()));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
