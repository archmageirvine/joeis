package irvine.oeis.a279;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A279305 T(n,k)=Number of nXk 0..2 arrays with no element equal to a strict majority of its king-move neighbors, with the exception of exactly two elements, and with new values introduced in order 0 sequentially upwards.
 * @author Gregory Morse
 */
public class A279305 extends ColorOrbitNeighborArray {

  /** Construct the sequence. */
  public A279305() {
    super(1, 1, 3, Directions.KING, true, 2);
  }
}
