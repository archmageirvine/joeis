package irvine.oeis.a299;

import irvine.math.partition.PrimeIndexSubsets;
import irvine.math.partition.PrimeIndexSubsets.Statistic;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A299702 Heinz numbers of knapsack partitions.
 * @author Gregory Morse
 */
public class A299702 extends FilterSequence {

  /** Construct the sequence. */
  public A299702() {
    super(1, new A000027(), n -> {
      final PrimeIndexSubsets s = new PrimeIndexSubsets(n);
      return s.count(Statistic.SUM).equals(s.submultisets());
    });
  }
}
