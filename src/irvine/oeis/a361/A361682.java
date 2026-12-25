package irvine.oeis.a361;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A361682 Array read by descending antidiagonals. A(n, k) is the number of multiset combinations of {0, 1} whose type is defined in the comments. Also A(n, k) = hypergeom([-k, -2], [1], n).
 * @author Gregory Morse
 */
public class A361682 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A361682() {
    super(0, 0, 0, -1, (n, k) -> new Q(Z.valueOf(1)).add(new Q(Z.valueOf(n).multiply(k).multiply(Z.valueOf(k).subtract(1).multiply(n).add(4)), 2)).toZ());
  }
}
