package irvine.oeis.a145;

import irvine.oeis.prime.SieveDeletionSequence;

/**
 * A145585 a(n) = number of numbers removed in each step of Eratosthenes's sieve for 2^7.
 * @author Gregory Morse
 */
public class A145585 extends SieveDeletionSequence {

  /** Construct the sequence. */
  public A145585() {
    super(128);
  }
}
