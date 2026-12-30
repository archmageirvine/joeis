package irvine.oeis.a376;

import irvine.math.z.Z;
import irvine.oeis.MultiplicativeSequence;

/**
 * A376318 The number of distinct values of x+y+z (mod n) when x*y*z = 1 (mod n).
 * @author Gregory Morse
 */
public class A376318 extends MultiplicativeSequence {

  /** Construct the sequence. */
  public A376318() {
    super(1, (p, e) -> Z.valueOf(count(p.intValueExact(), p.pow(e).intValueExact())));
  }

  private static int count(final int p, final int q) {
    final int[] inv = new int[q];
    final boolean[] seen = new boolean[q];
    int total = 0;
    for (int x = 1; x < q; ++x) {
      if (x % p != 0) {
        inv[x] = Z.valueOf(x).modInverse(Z.valueOf(q)).intValueExact();
        for (int y = 1; y <= x; ++y) {
          if (inv[y] != 0) {
            final int t = (int) ((x + (long) y + (long) inv[x] * inv[y]) % q);
            if (!seen[t]) {
              seen[t] = true;
              if (++total == q) {
                return q;
              }
            }
          }
        }
      }
    }
    return total;
  }
}
