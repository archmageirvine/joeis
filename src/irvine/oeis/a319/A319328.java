package irvine.oeis.a319;

import irvine.math.partition.PrimeIndexSubsets;
import irvine.math.partition.PrimeIndexSubsets.Statistic;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A319328 Heinz numbers of integer partitions such that not every distinct submultiset has a different GCD but every distinct submultiset has a different LCM.
 * @author Gregory Morse
 */
public class A319328 extends FilterSequence {

  /** Construct the sequence. */
  public A319328() {
    super(1, new A000027(), n -> {
      final PrimeIndexSubsets s = new PrimeIndexSubsets(n);
      return !s.count(Statistic.GCD).add(1).equals(s.submultisets()) && s.count(Statistic.LCM).add(1).equals(s.submultisets());
    });
  }
}
