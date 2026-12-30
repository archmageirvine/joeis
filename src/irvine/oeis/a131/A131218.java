package irvine.oeis.a131;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A131218 Array read by antidiagonals: A(n, k) = 1 if and only if the Gray codes for n and k have no bits in common.
 * @author Gregory Morse
 */
public class A131218 extends LambdaTriangle {

  /** Construct the sequence. */
  public A131218() {
    super(0, (n, k) -> disjoint(n - k, k) ? Z.ONE : Z.ZERO);
  }

  static boolean disjoint(final int n, final int k) {
    return ((n ^ (n >>> 1)) & (k ^ (k >>> 1))) == 0;
  }
}
