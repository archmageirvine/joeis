package irvine.oeis.a228;

import irvine.oeis.GaussianPrimeCensus;
import irvine.oeis.GaussianPrimeIterator;

/**
 * A228235 Number of Gaussian primes of norm less than or equal to n in the first quadrant on or below the first diagonal.
 * @author Gregory Morse
 */
public class A228235 extends GaussianPrimeCensus {

  /** Construct the sequence. */
  public A228235() {
    super(1, GaussianPrimeIterator.Sector.OCTANT, false, false);
  }
}
