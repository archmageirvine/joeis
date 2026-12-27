package irvine.oeis.a168;

import irvine.oeis.FilterSequence;
import irvine.oeis.a006.A006881;
import irvine.oeis.recur.FixedWindowSums;

/**
 * A168474 Primes of the form: sum of two consecutive products of two distinct primes.
 * @author Gregory Morse
 */
public class A168474 extends FilterSequence {

  /** Construct the sequence. */
  public A168474() {
    super(1, new FixedWindowSums(new A006881(), 2), k -> k.isProbablePrime());
  }
}
