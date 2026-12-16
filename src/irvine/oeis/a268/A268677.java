package irvine.oeis.a268;

import irvine.oeis.ComplementSequence;

/**
 * A268677 Complement of A268678; numbers that do not occur in A268395.
 * @author Gregory Morse
 */
public class A268677 extends ComplementSequence {

  /** Construct the sequence. */
  public A268677() {
    super(new A268678());
  }
}
