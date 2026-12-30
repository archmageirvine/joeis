package irvine.oeis.a262;

import irvine.oeis.FilterPositionSequence;

/**
 * A262378 Positions of prime numbers in A262358.
 * @author Gregory Morse
 */
public class A262378 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A262378() {
    super(1, 1, new A262358(), PRIME);
  }
}
