package irvine.oeis.a223;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A223126 T(n,k)=Number of nXk 0..2 arrays with no more than floor(nXk/2) elements equal to at least one horizontal or antidiagonal neighbor, with new values introduced in row major 0..2 order.
 * @author Gregory Morse
 */
public class A223126 extends ColorOrbitNeighborArray {

  /** Construct the sequence. */
  public A223126() {
    super(3, Directions.HORIZONTAL_ANTIDIAGONAL, true, false);
  }
}
