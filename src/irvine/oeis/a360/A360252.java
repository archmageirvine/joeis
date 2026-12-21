package irvine.oeis.a360;

import java.util.Arrays;

import irvine.oeis.PrimeIndexPredicateSequence;
import irvine.oeis.PrimeIndexStatistics;

/**
 * A360252 Numbers for which the prime indices have greater mean than the distinct prime indices.
 * @author Gregory Morse
 */
public class A360252 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A360252() {
    super(false, p -> PrimeIndexStatistics.mean(p).compareTo(PrimeIndexStatistics.mean(Arrays.stream(p).distinct().toArray())) > 0);
  }
}
