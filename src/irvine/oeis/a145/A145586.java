package irvine.oeis.a145;

import irvine.oeis.prime.SieveDeletionSequence;

/**
 * A145586 a(n) = number of numbers removed in each step of Eratosthenes's sieve for 2^8.
 * @author Gregory Morse
 */
public class A145586 extends SieveDeletionSequence {

  /** Construct the sequence. */
  public A145586() {
    super(256);
  }
}
