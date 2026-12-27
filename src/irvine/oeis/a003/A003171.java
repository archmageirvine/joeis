package irvine.oeis.a003;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A003171 Negated discriminants of orders of imaginary quadratic fields with 1 class per genus (a finite sequence).
 * @author Gregory Morse
 */
public class A003171 extends Sequence1 {

  private long mN = 2;

  private boolean is(final long n) {
    // All primitive reduced forms must be ambiguous. A nonambiguous
    // pair has a representative [a,b,c] with 0 < b < a < c.
    for (long b = 2 - (n & 1); 3 * b * b < n; b += 2) {
      final long ac = (b * b + n) / 4;
      for (long a = b + 1; a * a < ac; ++a) {
        if (ac % a == 0 && Functions.GCD.l(Functions.GCD.l(a, b), ac / a) == 1) {
          return false;
        }
      }
    }
    return true;
  }

  @Override
  public Z next() {
    do {
      ++mN;
    } while ((mN + 1 & 2) != 0 || !is(mN));
    return Z.valueOf(mN);
  }
}
