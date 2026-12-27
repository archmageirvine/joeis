package irvine.oeis.a168;

import irvine.oeis.FilterSequence;
import irvine.oeis.a006.A006881;
import irvine.oeis.recur.FixedWindowSums;

/**
 * A168475 Primes of the form: sum of 3 consecutive products of two distinct primes.
 * @author Gregory Morse
 */
public class A168475 extends FilterSequence {

  /** Construct the sequence. */
  public A168475() {
    super(1, new FixedWindowSums(new A006881(), 3), k -> k.isProbablePrime());
  }
}
