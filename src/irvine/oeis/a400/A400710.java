package irvine.oeis.a400;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A400710 Array T(n,k) (n&gt;=0, k&gt;=0) read by antidiagonals: T(n,k) is the number obtained by adding the binary expansions of n and k, where each 1 that is carried is shifted 3 places to the left (instead of 1 place as in normal addition).
 * @author Gregory Morse
 */
public class A400710 extends LambdaTriangle {

  static Z add(final long n, final long k) {
    Z a = Z.valueOf(n);
    Z b = Z.valueOf(k);
    while (!b.isZero()) {
      final Z carry = a.and(b).shiftLeft(3);
      a = a.xor(b);
      b = carry;
    }
    return a;
  }

  /** Construct the sequence. */
  public A400710() {
    super(0, (n, k) -> add(n - k, k));
  }
}
