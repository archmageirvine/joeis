package irvine.oeis.a301;

import irvine.math.partition.PrimeIndexSubsets;
import irvine.math.partition.PrimeIndexSubsets.Statistic;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A301970 Heinz numbers of integer partitions with more subset-products than subset-sums.
 * @author Gregory Morse
 */
public class A301970 extends FilterSequence {

  /** Construct the sequence. */
  public A301970() {
    super(1, new A000027(), n -> {
      final PrimeIndexSubsets s = new PrimeIndexSubsets(n);
      return s.count(Statistic.PRODUCT).compareTo(s.count(Statistic.SUM)) > 0;
    });
  }
}
