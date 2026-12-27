package irvine.oeis.a281;

import irvine.oeis.FilterSequence;
import irvine.oeis.a046.A046315;
import irvine.oeis.recur.FixedWindowSums;

/**
 * A281960 Primes that are the sum of three consecutive odd semiprimes.
 * @author Gregory Morse
 */
public class A281960 extends FilterSequence {

  /** Construct the sequence. */
  public A281960() {
    super(1, new FixedWindowSums(new A046315(), 3), PRIME);
  }
}
