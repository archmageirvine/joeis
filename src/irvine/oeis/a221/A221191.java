package irvine.oeis.a221;

import irvine.oeis.GridOccupancies;

/**
 * A221191 Number of nX4 arrays of occupancy after each element moves to some king-move neighbor.
 * @author Gregory Morse
 */
public class A221191 extends GridOccupancies {

  /** Construct the sequence. */
  public A221191() {
    super(4, KING, 9, false);
  }
}
