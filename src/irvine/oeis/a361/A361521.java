package irvine.oeis.a361;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A361521 Array read by descending antidiagonals. A(n, k) is the number of the nonempty multiset combinations of {0, 1} as defined in A361682.
 * @author Gregory Morse
 */
public class A361521 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A361521() {
    super(0, 0, 0, -1, (n, k) -> new Q(Z.valueOf(n).multiply(k).multiply(Z.valueOf(k).subtract(1).multiply(n).add(4)), 2).toZ());
  }
}
