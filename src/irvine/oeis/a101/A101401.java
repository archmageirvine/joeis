package irvine.oeis.a101;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A101401 Triangle read by rows: T(n,k) is the number of noncrossing trees with n edges in which the leftmost child of the root has degree k.
 * @author Gregory Morse
 */
public class A101401 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A101401() {
    super(1, 1, 0, (n, k) -> {
      final Q value = new Q(Z.valueOf(k).add(1).multiply(Z.TWO.multiply(k).add(1)), Z.THREE.multiply(n)
        .subtract(k).subtract(2)).multiply(Functions.BINOMIAL.z(Z.THREE.multiply(n).subtract(k)
        .subtract(2), Z.TWO.multiply(n).subtract(1)));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
