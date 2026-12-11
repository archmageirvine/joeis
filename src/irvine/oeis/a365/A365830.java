package irvine.oeis.a365;

import irvine.math.partition.PrimeIndexSubsets;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A365830 Heinz numbers of incomplete integer partitions, meaning not every number from 0 to A056239(n) is the sum of some submultiset.
 * @author Gregory Morse
 */
public class A365830 extends FilterSequence {

  /** Construct the sequence. */
  public A365830() {
    super(1, new A000027(), n -> {
      final PrimeIndexSubsets s = new PrimeIndexSubsets(n);
      return !s.leastMissing().isZero();
    });
  }
}
