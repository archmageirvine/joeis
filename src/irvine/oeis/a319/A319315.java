package irvine.oeis.a319;

import irvine.math.partition.PrimeIndexSubsets;
import irvine.math.partition.PrimeIndexSubsets.Statistic;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A319315 Heinz numbers of integer partitions such that every distinct submultiset has a different average.
 * @author Gregory Morse
 */
public class A319315 extends FilterSequence {

  /** Construct the sequence. */
  public A319315() {
    super(1, new A000027(), n -> {
      final PrimeIndexSubsets s = new PrimeIndexSubsets(n);
      return s.count(Statistic.AVERAGE).add(1).equals(s.submultisets());
    });
  }
}
