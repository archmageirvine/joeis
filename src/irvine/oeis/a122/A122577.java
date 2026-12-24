package irvine.oeis.a122;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A122577 First component of M(n)^n * v(n mod 4), where M(n) = [0, 1; 1, 2], [0, 1; 1, 1], or [0, 1; 1, 0] for n == 0, 1, or 2 (mod 3), and v(0..3) = [2, 2]^T, [2, 1]^T, [1, 2]^T, [1, 1]^T.
 * @author Gregory Morse
 */
public class A122577 extends Sequence1 {

  private int mN = 0;

  @Override
  public Z next() {
    // Apply the matrix (0, 1; 1, t) n times to the indicated binary pair.
    final int n = ++mN;
    final int t = 2 - n % 3;
    Z x = (n & 2) == 0 ? Z.TWO : Z.ONE;
    Z y = (n & 1) == 0 ? Z.TWO : Z.ONE;
    for (int j = 0; j < n; ++j) {
      final Z next = x.add(y.multiply(t));
      x = y;
      y = next;
    }
    return x;
  }
}
