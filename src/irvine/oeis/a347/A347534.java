package irvine.oeis.a347;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A347534 Number of partitions of n into at most 3 distinct squares.
 * @author Gregory Morse
 */
public class A347534 extends Sequence0 {
  private int mN = -1;

  @Override
  public Z next() {
    final int n = ++mN;
    final int root = Functions.SQRT.i(n);
    long count = root * root == n ? 1 : 0; // Includes the empty sum when n is zero.
    for (int a = 1; 2 * a * a < n; ++a) {
      final int rest = n - a * a;
      int b = a + 1;
      int c = Functions.SQRT.i(rest);
      if (c >= b && c * c == rest) {
        ++count;
      }
      while (b < c) {
        final long sum = (long) b * b + (long) c * c;
        if (sum == rest) {
          ++count;
          ++b;
          --c;
        } else if (sum < rest) {
          ++b;
        } else {
          --c;
        }
      }
    }
    return Z.valueOf(count);
  }
}
