package irvine.oeis.a221;

import irvine.oeis.GridOccupancies;

/**
 * A221190 Number of nX3 arrays of occupancy after each element moves to some king-move neighbor.
 * @author Gregory Morse
 */
public class A221190 extends GridOccupancies {

  /** Construct the sequence. */
  public A221190() {
    super(3, KING, 9, false);
  }
}
