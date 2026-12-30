package irvine.oeis.a327;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A327481 Triangle read by rows where T(n,k) is the number of nonempty subsets of {1..n} with mean k.
 * @author Gregory Morse
 */
public class A327481 extends BoundedLambdaTriangle {

  private static Z[] sums(final int n, final int limit) {
    final Z[] a = new Z[limit + 1];
    Arrays.fill(a, Z.ZERO);
    a[0] = Z.ONE;
    for (int i = 1; i <= Math.min(limit, n); ++i) {
      for (int j = limit; j >= i; --j) {
        a[j] = a[j].add(a[j - i]);
      }
    }
    return a;
  }

  /** Construct the sequence. */
  public A327481() {
    super(1, 1, 1, (n, k) -> {
      // Subtract k from each element and match equal sums on the two sides.
      final int m = Math.min(k - 1, n - k);
      final int limit = Math.toIntExact(m * (m + 1L) / 2);
      final Z[] a = sums(k - 1, limit);
      final Z[] b = sums(n - k, limit);
      Z t = Z.ZERO;
      for (int i = 0; i <= limit; ++i) {
        t = t.add(a[i].multiply(b[i]));
      }
      return t.multiply2().subtract(1);
    });
  }
}
