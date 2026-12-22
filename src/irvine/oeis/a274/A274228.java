package irvine.oeis.a274;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A274228 Triangle read by rows: T(n,k) (n&gt;=3, 0&lt;=k&lt;=n-3) = number of n-sequences of 0's and 1's with exactly one pair of adjacent 0's and exactly k pairs of adjacent 1's.
 * @author Gregory Morse
 */
public class A274228 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A274228() {
    super(3, 3, 0, (n, k) ->
      Z.valueOf(k).add(1).multiply(Functions.BINOMIAL.z(new Q(Z.valueOf(n).add(k).subtract(2), 2).floor(),
        Z.valueOf(k).add(1)).add(Functions.BINOMIAL.z(new Q(Z.valueOf(n).add(k).subtract(3), 2).floor(),
        Z.valueOf(k).add(1)))).add(Functions.BINOMIAL.z(new Q(Z.valueOf(n).add(k).subtract(3), 2).floor(),
        Z.valueOf(k)).multiply(2)));
  }
}
