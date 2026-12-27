package irvine.oeis.a265;

import irvine.oeis.FilterSequence;
import irvine.oeis.a002.A002476;
import irvine.oeis.recur.FixedWindowSums;

/**
 * A265915 Primes that are sum of 5 consecutive primes congruent to 1 mod 6.
 * @author Gregory Morse
 */
public class A265915 extends FilterSequence {

  /** Construct the sequence. */
  public A265915() {
    super(1, new FixedWindowSums(new A002476(), 5), PRIME);
  }
}
