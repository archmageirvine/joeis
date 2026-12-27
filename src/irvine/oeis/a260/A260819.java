package irvine.oeis.a260;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A260819 Positive integer solutions [a',b',c',d'] of the equation 1/a + 1/b + 1/c + 1/d = 1, for a &lt;= b &lt;= c &lt;= d, lexicographically sorted.
 * @author Georg Fischer, Gregory Morse
 */
public class A260819 extends FiniteSequence {

  /** Construct the sequence. */
  public A260819() {
    super(1, FINITE, new Z[0]);
    for (int a = 2; a <= 4; ++a) {
      for (int b = a; b * (a - 1) <= 3 * a; ++b) {
        final int r = a * b - a - b;
        if (r > 0) {
          // 1/c + 1/d = r/(ab), with c <= d.
          for (int c = Math.max(b, a * b / r + 1); r * c <= 2 * a * b; ++c) {
            final int numerator = a * b * c;
            final int denominator = r * c - a * b;
            if (numerator % denominator == 0) {
              add(Z.valueOf(a));
              add(Z.valueOf(b));
              add(Z.valueOf(c));
              add(Z.valueOf(numerator / denominator));
            }
          }
        }
      }
    }
  }
}
