package irvine.oeis.a397;

import irvine.oeis.FilterPositionSequence;

/**
 * A397054 Consider the Hilbert curve with its cells numbered starting at 0. Two players take turns and place knights at the smallest unoccupied cell not attacked by an existing knight of the other player. Sequence lists unoccupied cells.
 * @author Gregory Morse
 */
public class A397054 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A397054() {
    super(0, new A397055(), 0);
  }
}
