package irvine.oeis.a360;

import java.util.Arrays;

import irvine.oeis.PrimeIndexPredicateSequence;
import irvine.oeis.PrimeIndexStatistics;

/**
 * A360246 Numbers for which the prime indices do not have the same mean as the distinct prime indices.
 * @author Gregory Morse
 */
public class A360246 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A360246() {
    super(false, p -> PrimeIndexStatistics.mean(p).compareTo(PrimeIndexStatistics.mean(Arrays.stream(p).distinct().toArray())) != 0);
  }
}
