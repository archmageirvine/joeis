package irvine.oeis.a242;

import irvine.oeis.FilterPositionSequence;

/**
 * A242918 Positions of smaller of twin primes in A001359 with index 5.
 * @author Gregory Morse
 */
public class A242918 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A242918() {
    super(1, 1, new A242767(), 5L);
  }
}
