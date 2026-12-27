package irvine.oeis.a129;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A129450 a(n) = smallest perfect power that begins and ends with digit n, 1 &lt;= n &lt;= 9; one-digit numbers are excluded.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A129450 extends FiniteSequence {

  /** Construct the sequence. */
  public A129450() {
    super(1, FINITE, new Z[0]);
    final long[] minima = new long[10];
    // Seven digits suffice to find an example for every leading digit.
    final int limit = 10000000;
    for (long b = 2; b * b < limit; ++b) {
      for (long t = b * b; t < limit; t *= b) {
        if (t >= 10) {
          final int d = (int) (t % 10);
          if ((minima[d] == 0 || t < minima[d]) && Functions.LEADING_DIGIT.i(t) == d) {
            minima[d] = t;
          }
        }
      }
    }
    for (int d = 1; d < 10; ++d) {
      add(Z.valueOf(minima[d]));
    }
  }
}
