package irvine.oeis.a216;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A216255 Triangle read by rows: T(n,k) is the number of labeled rooted trees of height at most 2 that have exactly k nodes at a distance 2 from the root; n&gt;=1, 0&lt;=k&lt;=n-1.
 * @author Gregory Morse
 */
public class A216255 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A216255() {
    super(1, 1, 0, (n, k) ->
      Functions.BINOMIAL.z(Z.valueOf(n).subtract(1), Z.valueOf(k)).multiply(n).multiply(Z.valueOf(n)
        .subtract(k).subtract(1).pow(k)));
  }
}
