package irvine.oeis.a398;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A398373 Triangle read by rows: T(n, k) = binomial(n + k - 1, k) * n^(n - k).
 * @author Gregory Morse
 */
public class A398373 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A398373() {
    super(0, 0, 0, (n, k) -> new Q(Functions.BINOMIAL.z(Z.valueOf(n).add(k).subtract(1), Z.valueOf(k))).multiply(new Q(Z.valueOf(n)).pow(Z.valueOf(n).subtract(k).longValueExact())).toZ());
  }
}
