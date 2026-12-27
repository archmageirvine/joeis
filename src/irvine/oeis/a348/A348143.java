package irvine.oeis.a348;

import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A348143 Areas of integer-sided cyclic quadrilaterals whose area equals their perimeter.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A348143 extends FiniteSequence {

  /** Construct the sequence. */
  public A348143() {
    super(1, FINITE, new int[0]);
    // An odd perimeter is impossible by Brahmagupta's formula. Sort the
    // semiperimeter minus each side as a <= b <= c <= d; then abcd = (a+b+c+d)^2.
    final TreeSet<Integer> areas = new TreeSet<>();
    // d < a+b+c <= 3c gives ab < 48. Also ab > 4 by AM-GM.
    for (int a = 1; a * a < 48; ++a) {
      for (int b = Math.max(a, 4 / a + 1); a * b < 48; ++b) {
        // d-c < a+b implies ab < 4 + 4t + 2t^2 for t = (a+b)/c, hence t > 1/5.
        for (int c = b; c < 5 * (a + b); ++c) {
          for (int d = c; d < a + b + c; ++d) {
            final int s = a + b + c + d;
            if ((s & 1) == 0 && a * b * c * d == s * s) {
              areas.add(s);
            }
          }
        }
      }
    }
    for (final int n : areas) {
      add(Z.valueOf(n));
    }
  }
}
