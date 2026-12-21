package irvine.oeis.a326;

import java.util.Arrays;

import irvine.oeis.PrimeIndexStatistics;

/**
 * A326620 Denominator of the average of the set of distinct prime indices of n.
 * @author Gregory Morse
 */
public class A326620 extends PrimeIndexStatistics {

  /** Construct the sequence. */
  public A326620() {
    super(2, p -> mean(Arrays.stream(p).distinct().toArray()).den().longValueExact());
  }
}
