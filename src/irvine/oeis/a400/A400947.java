package irvine.oeis.a400;

import irvine.math.z.Z;
import irvine.oeis.FilterNumberSequence;

/**
 * A400947 Numbers w such that the Diophantine equation x^2 + y^3 + z^4 = w^5 where pairwise distinct x, y, z, w has a unique positive integer solution.
 * @author Sean A. Irvine
 */
public class A400947 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A400947() {
    super(1, w -> {
      final Z w5 = Z.valueOf(w).pow(5);
      int cnt = 0;
      long z = 0;
      while (true) {
        if (++z != w) {
          final Z s = w5.subtract(Z.valueOf(z).pow(4));
          if (s.signum() <= 0) {
            return cnt == 1;
          }
          long y = 0;
          while (true) {
            if (++y != z && y != w) {
              final Z t = s.subtract(Z.valueOf(y).pow(3));
              if (t.signum() <= 0) {
                break;
              }
              final Z[] sx = t.sqrtAndRemainder();
              if (sx[1].isZero()) {
                final long x = sx[0].longValueExact();
                if (x != y && x != z && x != w && ++cnt > 1) {
                  return false;
                }
              }
            }
          }
        }
      }
    });
  }
}
