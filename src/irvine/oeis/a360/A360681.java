package irvine.oeis.a360;

import java.util.Arrays;

import irvine.oeis.PrimeIndexPredicateSequence;
import irvine.oeis.PrimeIndexStatistics;

/**
 * A360681 Numbers for which the prime signature has the same median as the first differences of 0-prepended prime indices.
 * @author Gregory Morse
 */
public class A360681 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A360681() {
    super(true, p -> median2(Arrays.stream(runs(p)).sorted().toArray()) == PrimeIndexStatistics.gapMedian2(p));
  }
}
