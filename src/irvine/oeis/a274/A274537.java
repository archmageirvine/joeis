package irvine.oeis.a274;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A274537 Number T(n,k) of set partitions of [n] into k blocks such that each element is contained in a block whose index parity coincides with the parity of the element; triangle T(n,k), n&gt;=0, 0&lt;=k&lt;=n, read by rows.
 * @author Gregory Morse
 */
public class A274537 extends Triangle {

  @Override
  protected Z compute(final int n, final int k) {
    if (n == 0) {
      return Z.ONE;
    }
    // Append n to a matching block, or start a new block with index k.
    return get(n - 1, k).multiply((k + (n & 1)) / 2)
      .add(((n - k) & 1) == 0 ? get(n - 1, k - 1) : Z.ZERO);
  }
}
