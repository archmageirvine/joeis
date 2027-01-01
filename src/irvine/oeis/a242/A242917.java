package irvine.oeis.a242;

import irvine.oeis.FilterPositionSequence;

/**
 * A242917 Positions of smaller of twin primes in A001359 with index 4.
 * @author Gregory Morse
 */
public class A242917 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A242917() {
    super(1, 1, new A242767(), 4L);
  }
}
