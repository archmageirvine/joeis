package irvine.oeis.a355;

import java.util.stream.IntStream;

import irvine.oeis.PrimeIndexStatistics;

/**
 * A355523 Number of distinct differences between adjacent prime indices of n.
 * @author Gregory Morse
 */
public class A355523 extends PrimeIndexStatistics {

  /** Construct the sequence. */
  public A355523() {
    super(1, p -> IntStream.range(1, p.length).map(k -> p[k - 1] - p[k]).distinct().count());
  }
}
