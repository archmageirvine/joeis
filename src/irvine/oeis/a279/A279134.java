package irvine.oeis.a279;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A279134 T(n,k)=Number of nXk 0..1 arrays with no element equal to a strict majority of its horizontal and vertical neighbors, with the exception of exactly two elements, and with new values introduced in order 0 sequentially upwards.
 * @author Gregory Morse
 */
public class A279134 extends ColorOrbitNeighborArray {

  /** Construct the sequence. */
  public A279134() {
    super(1, 1, 2, Directions.VERTICAL, true, 2);
  }
}
