package irvine.oeis.a353;

import java.util.HashSet;
import java.util.Set;

import irvine.oeis.PrimeIndexStatistics;

/**
 * A353861 Number of distinct weak run-sums of the prime indices of n.
 * @author Gregory Morse
 */
public class A353861 extends PrimeIndexStatistics {

  /** Construct the sequence. */
  public A353861() {
    super(1, p -> {
      final Set<Long> sums = new HashSet<>();
      sums.add(0L);
      long s = 0;
      for (int k = 0; k < p.length; ++k) {
        s = k == 0 || p[k] != p[k - 1] ? p[k] : s + p[k];
        sums.add(s);
      }
      return sums.size();
    });
  }
}
