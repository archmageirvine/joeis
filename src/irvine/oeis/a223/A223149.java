package irvine.oeis.a223;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A223149 T(n,k)=Number of nXk 0..2 arrays with no more than floor(nXk/2) elements equal to at least one horizontal, vertical or antidiagonal neighbor, with new values introduced in row major 0..2 order.
 * @author Gregory Morse
 */
public class A223149 extends ColorOrbitNeighborArray {

  /** Construct the sequence. */
  public A223149() {
    super(3, Directions.VERTICAL_ANTIDIAGONAL, true, false);
  }
}
