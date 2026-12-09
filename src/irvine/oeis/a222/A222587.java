package irvine.oeis.a222;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A222587 T(n,k)=Number of nXk 0..2 arrays with no more than floor(nXk/2) elements unequal to at least one horizontal or vertical neighbor, with new values introduced in row major 0..2 order.
 * @author Gregory Morse
 */
public class A222587 extends ColorOrbitNeighborArray {

  /** Construct the sequence. */
  public A222587() {
    super(3, Directions.VERTICAL, false, false);
  }
}
