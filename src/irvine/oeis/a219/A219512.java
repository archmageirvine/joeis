package irvine.oeis.a219;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A219512 Triangle of third-order Eulerian numbers: 3-Stirling permutations enumerated by ascents.
 * @author Gregory Morse
 */
public class A219512 extends Triangle {

  /** Construct the sequence. */
  public A219512() {
    setOffset(1);
  }

  @Override
  protected Z compute(final int n, final int k) {
    return n == 0 ? Z.ONE : get(n - 1, k).multiply(k + 1L)
      .add(get(n - 1, k - 1).multiply(3L * n - k + 1));
  }
}
