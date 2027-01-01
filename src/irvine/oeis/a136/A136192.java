package irvine.oeis.a136;

import irvine.oeis.FilterSequence;
import irvine.oeis.a092.A092110;

/**
 * A136192 Primes p such that 2p-3 and 2p+3 are both prime (A092110), with last decimal of p being 7.
 * @author Gregory Morse
 */
public class A136192 extends FilterSequence {

  /** Construct the sequence. */
  public A136192() {
    super(1, new A092110(), p -> p.mod(10) == 7);
  }
}
