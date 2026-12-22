package irvine.oeis.a128;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A128282 Regular symmetric triangle, read by rows, whose left half consists of the positive integers.
 * @author Gregory Morse
 */
public class A128282 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A128282() {
    super(0, 0, 0, (n, k) -> {
      final Q value = new Q(Z.valueOf(1)).add(new Q(Z.valueOf(n).add(1).multiply(n), 4))
        .add(Z.valueOf(k).min(Z.valueOf(n).subtract(k))).add(new Q(new Q(n, 2).ceiling(), 2));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
