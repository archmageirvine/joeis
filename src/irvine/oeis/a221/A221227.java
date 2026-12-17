package irvine.oeis.a221;

import irvine.oeis.GridOccupancies;

/**
 * A221227 Number of nX3 arrays of occupancy after each element moves to some king-move neighbor, with no occupancy greater than 2.
 * @author Gregory Morse
 */
public class A221227 extends GridOccupancies {

  /** Construct the sequence. */
  public A221227() {
    super(3, KING, 2, false);
  }
}
