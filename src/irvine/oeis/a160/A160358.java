package irvine.oeis.a160;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a133.A133547;

/**
 * A160358 Indices of primes in A133547, i.e., numbers n such that the sum of the squares of the first n odd primes is prime.
 * @author Gregory Morse
 */
public class A160358 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A160358() {
    super(1, 1, new A133547(), k -> k.isProbablePrime());
  }
}
