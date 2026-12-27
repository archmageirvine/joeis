package irvine.oeis.a304;

import irvine.oeis.FilterSequence;
import irvine.oeis.a002.A002144;
import irvine.oeis.recur.FixedWindowSums;

/**
 * A304356 Primes that are the sum of three consecutive primes == 1 (mod 4).
 * @author Gregory Morse
 */
public class A304356 extends FilterSequence {

  /** Construct the sequence. */
  public A304356() {
    super(1, new FixedWindowSums(new A002144(), 3), PRIME);
  }
}
