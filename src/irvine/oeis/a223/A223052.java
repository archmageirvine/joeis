package irvine.oeis.a223;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A223052 T(n,k)=Number of nXk 0..3 arrays with exactly floor(nXk/2) elements equal to at least one horizontal, diagonal or antidiagonal neighbor, with new values introduced in row major 0..3 order.
 * @author Gregory Morse
 */
public class A223052 extends ColorOrbitNeighborArray {

  /** Construct the sequence. */
  public A223052() {
    super(4, Directions.DIAGONAL_ANTIDIAGONAL, true, true);
  }
}
