package irvine.oeis.a006;

import java.util.HashSet;
import java.util.Set;

import irvine.math.LongUtils;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A006375 Number of equivalence classes of cycles (or periods) of reduced indefinite binary quadratic forms of determinant -n (see comments).
 * @author Gregory Morse
 */
public class A006375 extends Sequence1 {

  private int mN = 0;

  // A split form is y*(2*r*x + c*y). Changing the second basis vector
  // identifies c modulo 2*r; changing signs lets us take 0 <= c <= r.
  // Interchanging the primitive factors in y*(m*x + u*y), with
  // gcd(m,u)=1 after removing the content, sends u to +/-1/u modulo m.
  private long split(final int r) {
    long count = 1; // c = 0
    for (int c = 1; c <= r; ++c) {
      final int g = Functions.GCD.i(c, 2 * r);
      final long v = g * LongUtils.modInverse(c / g, 2L * r / g);
      if (c <= Math.min(v, 2L * r - v)) {
        ++count;
      }
    }
    return count;
  }

  @Override
  public Z next() {
    final int r = Functions.SQRT.i(++mN);
    if (r * r == mN) {
      return Z.valueOf(split(r));
    }
    final Set<Long> seen = new HashSet<>();
    long count = 0;
    for (int b = 1; b <= r; ++b) {
      // Up to signs and interchange take [a,b,-c] with a <= c,
      // ac = n-b^2 and sqrt(n)-b < a (the reduction condition).
      final int ac = mN - b * b;
      for (int a = r - b + 1; (long) a * a <= ac; ++a) {
        if (ac % a == 0 && !seen.contains((long) a * r + b)) {
          ++count;
          // Walk the entire cycle, marking its reverse at the same time.
          int u = a;
          int v = b;
          do {
            seen.add((long) u * r + v);
            seen.add((long) ((mN - v * v) / u) * r + v);
            v = r - (r + v) % u;
            u = (mN - v * v) / u;
          } while (u != a || v != b);
        }
      }
    }
    return Z.valueOf(count);
  }
}
