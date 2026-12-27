package irvine.oeis.a207;

import irvine.oeis.FilterSequence;
import irvine.oeis.a034.A034962;
import irvine.oeis.recur.FixedWindowSums;

/**
 * A207527 Primes that are the sum of three consecutive primes in A034962.
 * @author Gregory Morse
 */
public class A207527 extends FilterSequence {

  /** Construct the sequence. */
  public A207527() {
    super(1, new FixedWindowSums(new A034962(), 3), PRIME);
  }
}
