package irvine.oeis.a326;

import java.util.Arrays;

import irvine.oeis.PrimeIndexStatistics;

/**
 * A326619 Numerator of the average of the set of distinct prime indices of n.
 * @author Gregory Morse
 */
public class A326619 extends PrimeIndexStatistics {

  /** Construct the sequence. */
  public A326619() {
    super(2, p -> mean(Arrays.stream(p).distinct().toArray()).num().longValueExact());
  }
}
