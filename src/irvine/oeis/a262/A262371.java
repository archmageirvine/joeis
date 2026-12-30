package irvine.oeis.a262;

import irvine.oeis.FilterPositionSequence;

/**
 * A262371 Positions of prime numbers in A262356.
 * @author Gregory Morse
 */
public class A262371 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A262371() {
    super(1, 1, new A262356(), PRIME);
  }
}
