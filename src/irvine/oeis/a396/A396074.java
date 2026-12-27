package irvine.oeis.a396;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A396074 a(n) is the smallest number P such that for some number K there exists a partition of P with K parts that has exactly n parts p with the property that each p appears in exactly P*K/100 parts.
 * @author Sean A. Irvine, Gregory Morse
 */
public class A396074 extends FiniteSequence {

  /** Construct the sequence. */
  public A396074() {
    super(1, FINITE, new Z[0]);
    // A qualifying value p occurs p*K/100 times. For K = d*r with d = gcd(K,100),
    // each such count is a multiple of r. Filling spare places with the smallest
    // nonqualifying value q gives a lower bound scaled by r, so try K = d alone.
    for (int n = 1; n * (n + 1) <= 200; ++n) {
      int best = Integer.MAX_VALUE;
      for (int d = 1; d <= 100; ++d) {
        if (100 % d == 0) {
          for (int q = 1; q <= (d == 100 ? n + 1 : 1); ++q) {
            // All values below q are required. Above q take the cheapest remaining
            // values, since replacing j copies of q by j copies of p costs j*(p-q).
            int sum = 0;
            int left = d;
            int count = 0;
            for (int j = 1; count < n; ++j) {
              final int p = j * (100 / d);
              if (p != q) {
                ++count;
                sum += j * p;
                left -= j;
              }
            }
            // q cannot qualify accidentally: that would make 100 triangular.
            if (left >= 0) {
              best = Math.min(best, sum + left * q);
            }
          }
        }
      }
      add(Z.valueOf(best));
    }
  }
}
