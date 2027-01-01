package irvine.oeis.a242;

import irvine.oeis.FilterPositionSequence;

/**
 * A242919 Positions of smaller of twin primes in A001359 with index 6.
 * @author Gregory Morse
 */
public class A242919 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A242919() {
    super(1, 1, new A242767(), 6L);
  }
}
