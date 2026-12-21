package irvine.oeis.a274;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A274742 Triangle read by rows: T(n,k) (n&gt;=3, 0&lt;=k&lt;=n-3) = number of n-sequences of 0's and 1's that begin with 1 and have exactly one pair of adjacent 0's and exactly k pairs of adjacent 1's.
 * @author Gregory Morse
 */
public class A274742 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A274742() {
    super(3, 3, 0, (n, k) ->
      Functions.BINOMIAL.z(new Q(Z.valueOf(n).add(k).subtract(2), 2).floor(), Z.valueOf(k))
        .multiply(new Q(Z.valueOf(n).subtract(k).subtract(1), 2).floor()));
  }
}
