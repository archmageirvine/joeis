package irvine.oeis.a120;

import irvine.math.z.Z;

/**
 * A120060 Triangle read by rows: T(n,k) is the number of Dyck n-paths (A000108) whose longest sawtooth has size k.
 * @author Gregory Morse
 */
public class A120060 extends A120059 {

  @Override
  protected Z excluded(final Z[] c, final int j, final int k) {
    Z sum = Z.ZERO;
    for (int i = j - k - 1; i >= 0; i -= k + 1) {
      sum = sum.add(c[i]);
      if (i > 0) {
        sum = sum.subtract(c[i - 1]);
      }
    }
    return sum;
  }
}
