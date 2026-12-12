package irvine.oeis.a228;

import irvine.oeis.GaussianPrimeCensus;
import irvine.oeis.GaussianPrimeIterator;

/**
 * A228233 Number of Gaussian primes of norm less than or equal to n in the first quadrant.
 * @author Gregory Morse
 */
public class A228233 extends GaussianPrimeCensus {

  /** Construct the sequence. */
  public A228233() {
    super(1, GaussianPrimeIterator.Sector.CLOSED_QUADRANT, false, false);
  }
}
