package irvine.oeis.a319;

import irvine.math.partition.PrimeIndexSubsets;
import irvine.math.partition.PrimeIndexSubsets.Statistic;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A319327 Heinz numbers of integer partitions such that every distinct submultiset has a different LCM.
 * @author Gregory Morse
 */
public class A319327 extends FilterSequence {

  /** Construct the sequence. */
  public A319327() {
    super(1, new A000027(), n -> {
      final PrimeIndexSubsets s = new PrimeIndexSubsets(n);
      return s.count(Statistic.LCM).add(1).equals(s.submultisets());
    });
  }
}
