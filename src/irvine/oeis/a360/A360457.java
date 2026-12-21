package irvine.oeis.a360;

import java.util.Arrays;

import irvine.oeis.PrimeIndexStatistics;

/**
 * A360457 Two times the median of the set of distinct prime indices of n; a(1) = 1.
 * @author Gregory Morse
 */
public class A360457 extends PrimeIndexStatistics {

  /** Construct the sequence. */
  public A360457() {
    super(1, p -> p.length == 0 ? 1 : median2(Arrays.stream(p).distinct().toArray()));
  }
}
