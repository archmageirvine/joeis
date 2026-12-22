package irvine.oeis.a111;

import irvine.oeis.FilterSequence;
import irvine.oeis.a109.A109890;

/**
 * A111239 Primes in the order in which they appear in A109890.
 * @author Gregory Morse
 */
public class A111239 extends FilterSequence {

  /** Construct the sequence. */
  public A111239() {
    super(1, new A109890(), PRIME);
  }
}
