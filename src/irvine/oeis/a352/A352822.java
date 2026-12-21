package irvine.oeis.a352;

import irvine.oeis.PrimeIndexStatistics;

/**
 * A352822 Number of fixed points y(i) = i, where y is the weakly increasing sequence of prime indices of n.
 * @author Gregory Morse
 */
public class A352822 extends PrimeIndexStatistics {

  /** Construct the sequence. */
  public A352822() {
    super(1, PrimeIndexStatistics::fixedPoints);
  }
}
