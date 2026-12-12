package irvine.oeis.a228;

import irvine.oeis.GaussianPrimeCensus;
import irvine.oeis.GaussianPrimeIterator;

/**
 * A228232 Number of strict Gaussian primes of norm less than or equal to n in the first quadrant.
 * @author Gregory Morse
 */
public class A228232 extends GaussianPrimeCensus {

  /** Construct the sequence. */
  public A228232() {
    super(1, GaussianPrimeIterator.Sector.CLOSED_QUADRANT, true, false);
  }
}
