package irvine.oeis.a403;

import irvine.oeis.FilterSequence;

/**
 * A403477 Primes equal to perimeter + inradius of a primitive Pythagorean triple.
 * @author Sean A. Irvine
 */
public class A403477 extends FilterSequence {

  /** Construct the sequence. */
  public A403477() {
    super(1, new A403478(), PRIME);
  }
}
