package irvine.oeis.a221;

import irvine.oeis.GridOccupancies;

/**
 * A221336 Number of nX4 arrays of occupancy after each element stays put or moves to some king-move neighbor, with every occupancy equal to zero or two.
 * @author Gregory Morse
 */
public class A221336 extends GridOccupancies {

  /** Construct the sequence. */
  public A221336() {
    super(4, KING | STAY, 2, true);
  }
}
