package irvine.oeis.a401;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A401502 Triangle read by rows: T(n, k) is the number of partitions of the set {1, 2, ..., n+k} into k nonempty lists, such that the smallest element of each list is not in the initial position. The lists themselves are unordered.
 * @author Gregory Morse
 */
public class A401502 extends Triangle {

  /** Construct the sequence. */
  public A401502() {
    setOffset(0);
  }

  @Override
  public Z compute(final int n, final int k) {
    return n == 0 ? Z.ONE : get(n - 1, k - 1).add(get(n - 1, k).multiply2()).subtract(get(n - 2, k)
      .multiply(n + k - 2)).multiply(n + k - 1);
  }
}
