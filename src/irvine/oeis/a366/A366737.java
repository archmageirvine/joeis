package irvine.oeis.a366;

import java.util.Arrays;

import irvine.oeis.PrimeIndexStatistics;

/**
 * A366737 Number of numbers k &lt;= A056239(n) that can be written as a linear combination of the prime indices of n (allowing coefficients of 0).
 * @author Gregory Morse
 */
public class A366737 extends PrimeIndexStatistics {

  /** Construct the sequence. */
  public A366737() {
    super(1, p -> {
      final int n = Arrays.stream(p).reduce(0, Math::addExact);
      final boolean[] seen = new boolean[n + 1];
      seen[0] = true;
      int count = 0;
      for (final int v : p) {
        for (int k = v; k <= n; ++k) {
          if (!seen[k] && seen[k - v]) {
            seen[k] = true;
            ++count;
          }
        }
      }
      return count;
    });
  }
}
