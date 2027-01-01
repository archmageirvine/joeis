package irvine.oeis.a242;

import irvine.oeis.FilterPositionSequence;

/**
 * A242913 Positions of smaller of twin primes in A001359 with index 3.
 * @author Gregory Morse
 */
public class A242913 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A242913() {
    super(1, 1, new A242767(), 3L);
  }
}
