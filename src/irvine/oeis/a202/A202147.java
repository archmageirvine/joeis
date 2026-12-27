package irvine.oeis.a202;

import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A202147 Numbers k such that the sum of digits^4 of k equals Sum_{d|k, 1&lt;d&lt;k} d.
 * @author Georg Fischer, Gregory Morse
 */
public class A202147 extends FiniteSequence {

  A202147(final int power) {
    super(1, FINITE, new Z[0]);
    final int[] powers = new int[10];
    for (int d = 0; d < powers.length; ++d) {
      powers[d] = Z.valueOf(d).pow(power).intValueExact();
    }
    // Write k = p*m for its least prime factor p. Then sqrt(k) <= m <= digits(k)*9^power,
    // ruling out 11 or more digits for power <= 4.
    final int limit = 10 * powers[9];
    final int[] sigma = new int[limit + 1];
    final int[] least = new int[limit + 1];
    final TreeSet<Z> solutions = new TreeSet<>();
    for (int d = 1; d <= limit; ++d) {
      for (int j = d; j <= limit; j += d) {
        sigma[j] += d;
        if (d > 1 && least[j] == 0) {
          least[j] = d;
        }
      }
    }
    for (int m = 2; m <= limit; ++m) {
      for (int p = 2; p <= least[m]; ++p) {
        if (least[p] == p) {
          int t = m;
          while (t % p == 0) {
            t /= p;
          }
          // sigma(p*m) = p*sigma(m) + sigma(t), with p not dividing t.
          final long target = (long) p * (sigma[m] - m) + sigma[t] - 1;
          if (target <= limit) {
            final long k = (long) p * m;
            int sum = 0;
            for (long v = k; v != 0; v /= 10) {
              sum += powers[(int) (v % 10)];
            }
            if (sum == target) {
              solutions.add(Z.valueOf(k));
            }
          }
        }
      }
    }
    for (final Z k : solutions) {
      add(k);
    }
  }

  /** Construct the sequence. */
  public A202147() {
    this(4);
  }
}
