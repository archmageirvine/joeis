package irvine.oeis.a365;

import irvine.math.partition.PrimeIndexSubsets;
import irvine.math.partition.PrimeIndexSubsets.Statistic;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A365919 Heinz numbers of integer partitions with the same number of distinct positive subset-sums as distinct non-subset-sums.
 * @author Gregory Morse
 */
public class A365919 extends FilterSequence {

  /** Construct the sequence. */
  public A365919() {
    super(1, new A000027(), n -> {
      final PrimeIndexSubsets s = new PrimeIndexSubsets(n);
      return s.count(Statistic.SUM).subtract(1).multiply2().equals(s.weight());
    });
  }
}
