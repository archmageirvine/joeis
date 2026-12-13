package irvine.oeis.a279;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A279805 T(n,k)=Number of nXk 0..2 arrays with no element equal to a strict majority of its horizontal, vertical and antidiagonal neighbors, with the exception of exactly one element, and with new values introduced in order 0 sequentially upwards.
 * @author Gregory Morse
 */
public class A279805 extends ColorOrbitNeighborArray {

  /** Construct the sequence. */
  public A279805() {
    super(1, 1, 3, Directions.VERTICAL_ANTIDIAGONAL, true, 1);
  }
}
