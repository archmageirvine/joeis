package irvine.oeis.a122;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A122577 A nonsense sequence.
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
