package irvine.oeis.a145;

import irvine.oeis.prime.SieveDeletionSequence;

/**
 * A145537 a(n) is the number of numbers removed in each step of Eratosthenes's sieve for 10!.
 * @author Gregory Morse
 */
public class A145537 extends SieveDeletionSequence {

  /** Construct the sequence. */
  public A145537() {
    super(3628800);
  }
}
