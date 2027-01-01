package irvine.oeis.a366;

import java.util.HashSet;
import java.util.Set;

import irvine.oeis.PrimeIndexStatistics;

/**
 * A366739 Number of distinct semi-sums of the multiset of prime indices of n. Number of distinct sums of prime indices of semiprime divisors of n (counted by A086971).
 * @author Gregory Morse
 */
public class A366739 extends PrimeIndexStatistics {

  /**
   * Construct the sequence.
   * @param repeats allow the same position twice
   */
  protected A366739(final boolean repeats) {
    super(1, p -> {
      final Set<Integer> sums = new HashSet<>();
      for (int i = 0; i < p.length; ++i) {
        for (int j = repeats ? i : i + 1; j < p.length; ++j) {
          sums.add(p[i] + p[j]);
        }
      }
      return sums.size();
    });
  }

  /** Construct the sequence. */
  public A366739() {
    this(false);
  }
}
