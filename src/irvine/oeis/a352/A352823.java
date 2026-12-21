package irvine.oeis.a352;

import irvine.oeis.PrimeIndexStatistics;

/**
 * A352823 Number of nonfixed points y(i) != i, where y is the weakly increasing sequence of prime indices of n.
 * @author Gregory Morse
 */
public class A352823 extends PrimeIndexStatistics {

  /** Construct the sequence. */
  public A352823() {
    super(1, p -> p.length - fixedPoints(p));
  }
}
