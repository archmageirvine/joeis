package irvine.oeis.a304;

import irvine.oeis.FilterSequence;
import irvine.oeis.a002.A002145;
import irvine.oeis.recur.FixedWindowSums;

/**
 * A304358 Primes that are the sum of three consecutive primes == 3 (mod 4).
 * @author Gregory Morse
 */
public class A304358 extends FilterSequence {

  /** Construct the sequence. */
  public A304358() {
    super(1, new FixedWindowSums(new A002145(), 3), PRIME);
  }
}
