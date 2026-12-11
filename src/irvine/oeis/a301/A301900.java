package irvine.oeis.a301;

import irvine.math.partition.PrimeIndexSubsets;
import irvine.math.partition.PrimeIndexSubsets.Statistic;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A301900 Heinz numbers of strict non-knapsack partitions. Squarefree numbers such that more than one divisor has the same Heinz weight A056239(d).
 * @author Gregory Morse
 */
public class A301900 extends FilterSequence {

  /** Construct the sequence. */
  public A301900() {
    super(1, new A000027(), n -> {
      final PrimeIndexSubsets s = new PrimeIndexSubsets(n);
      return s.strict() && !s.count(Statistic.SUM).equals(s.submultisets());
    });
  }
}
