package irvine.oeis.a166;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A166315 Lexicographically earliest binary de Bruijn sequences, B(2,n).
 * @author Gregory Morse
 */
public class A166315 extends Sequence1 {

  private int mN = 0;

  private static void append(final StringBuilder s, final int[] a, final int n, final int t, final int p) {
    if (t > n) {
      if (n % p == 0) {
        for (int k = 1; k <= p; ++k) {
          s.append((char) ('0' + a[k]));
        }
      }
    } else {
      a[t] = a[t - p];
      append(s, a, n, t + 1, p);
      if (a[t] == 0) {
        a[t] = 1;
        append(s, a, n, t + 1, t);
      }
    }
  }

  @Override
  public Z next() {
    ++mN;
    // Concatenate the Lyndon words whose lengths divide the order.
    final StringBuilder s = new StringBuilder();
    append(s, new int[mN + 1], mN, 1, 1);
    return new Z(s.toString(), 2);
  }
}
