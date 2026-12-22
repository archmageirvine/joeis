package irvine.oeis.a145;

import irvine.oeis.prime.SieveDeletionSequence;

/**
 * A145587 a(n) = number of numbers removed in each step of Eratosthenes's sieve for 2^9.
 * @author Gregory Morse
 */
public class A145587 extends SieveDeletionSequence {

  /** Construct the sequence. */
  public A145587() {
    super(512);
  }
}
