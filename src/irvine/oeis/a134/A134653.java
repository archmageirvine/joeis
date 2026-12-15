package irvine.oeis.a134;

import irvine.oeis.GaussianPrimeCensus;
import irvine.oeis.GaussianPrimeIterator;

/**
 * A134653 Number of Gaussian primes a+b*i in the first quadrant (a&gt;0,b&gt;=0) such that n&lt;norm&lt;=1+n.
 * @author Gregory Morse
 */
public class A134653 extends GaussianPrimeCensus {

  /** Construct the sequence. */
  public A134653() {
    super(0, GaussianPrimeIterator.Sector.OPEN_IMAGINARY_AXIS, false, true);
  }
}
