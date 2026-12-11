package irvine.oeis.a326;

import irvine.math.partition.PrimeIndexSubsets;
import irvine.math.partition.PrimeIndexSubsets.Statistic;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A326019 Heinz numbers of non-knapsack partitions such that every non-singleton submultiset has a different sum.
 * @author Gregory Morse
 */
public class A326019 extends FilterSequence {

  /** Construct the sequence. */
  public A326019() {
    super(1, new A000027(), n -> {
      final PrimeIndexSubsets s = new PrimeIndexSubsets(n);
      return !s.count(Statistic.SUM).equals(s.submultisets()) && s.uniqueNonsingletonSums();
    });
  }
}
