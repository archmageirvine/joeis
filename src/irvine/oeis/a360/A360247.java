package irvine.oeis.a360;

import java.util.Arrays;

import irvine.oeis.PrimeIndexPredicateSequence;
import irvine.oeis.PrimeIndexStatistics;

/**
 * A360247 Numbers for which the prime indices have the same mean as the distinct prime indices.
 * @author Gregory Morse
 */
public class A360247 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A360247() {
    super(true, p -> PrimeIndexStatistics.mean(p).compareTo(PrimeIndexStatistics.mean(Arrays.stream(p).distinct().toArray())) == 0);
  }
}
