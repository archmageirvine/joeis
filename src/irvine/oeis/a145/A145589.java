package irvine.oeis.a145;

import irvine.oeis.prime.SieveDeletionSequence;

/**
 * A145589 a(n) = number of numbers removed in each step of Eratosthenes's sieve for 2^11.
 * @author Gregory Morse
 */
public class A145589 extends SieveDeletionSequence {

  /** Construct the sequence. */
  public A145589() {
    super(2048);
  }
}
