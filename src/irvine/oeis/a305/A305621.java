package irvine.oeis.a305;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A305621 Triangle read by rows: T(n,k) is the number of rows of n colors with exactly k different colors counting chiral pairs as equivalent, i.e., the rows are reversible.
 * @author Gregory Morse
 */
public class A305621 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A305621() {
    super(1, 1, 1, (n, k) -> {
      final Q value = new Q(Functions.FACTORIAL.z(k), 2).multiply(Functions.STIRLING2.z(Z.valueOf(n), Z.valueOf(k))
        .add(Functions.STIRLING2.z(new Q(n, 2).ceiling(), Z.valueOf(k))));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
