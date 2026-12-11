package irvine.oeis.a301;

import irvine.math.partition.PrimeIndexSubsets;
import irvine.math.partition.PrimeIndexSubsets.Statistic;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A301899 Heinz numbers of strict knapsack partitions. Squarefree numbers such that every divisor has a different Heinz weight A056239(d).
 * @author Gregory Morse
 */
public class A301899 extends FilterSequence {

  /** Construct the sequence. */
  public A301899() {
    super(1, new A000027(), n -> {
      final PrimeIndexSubsets s = new PrimeIndexSubsets(n);
      return s.strict() && s.count(Statistic.SUM).equals(s.submultisets());
    });
  }
}
