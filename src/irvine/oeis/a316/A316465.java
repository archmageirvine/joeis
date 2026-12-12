package irvine.oeis.a316;

import irvine.math.partition.PrimeIndexSubsets;
import irvine.math.partition.PrimeIndexSubsets.Statistic;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A316465 Heinz numbers of integer partitions such that every nonempty submultiset has an integer average.
 * @author Gregory Morse
 */
public class A316465 extends FilterSequence {

  /** Construct the sequence. */
  public A316465() {
    super(1, new A000027(), n -> {
      final PrimeIndexSubsets s = new PrimeIndexSubsets(n);
      return s.count(Statistic.INTEGER_AVERAGE).equals(s.count(Statistic.AVERAGE));
    });
  }
}
