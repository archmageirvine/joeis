package irvine.oeis.a277;

import irvine.oeis.FilterPositionSequence;

/**
 * A277706 Positions of nonsquares in A277699.
 * @author Gregory Morse
 */
public class A277706 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A277706() {
    super(1, 1, new A277699(), n -> !n.isSquare());
  }
}
