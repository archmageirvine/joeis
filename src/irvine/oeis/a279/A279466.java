package irvine.oeis.a279;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A279466 T(n,k)=Number of nXk 0..1 arrays with no element equal to a strict majority of its horizontal, vertical and antidiagonal neighbors, with the exception of exactly one element, and with new values introduced in order 0 sequentially upwards.
 * @author Gregory Morse
 */
public class A279466 extends ColorOrbitNeighborArray {

  /** Construct the sequence. */
  public A279466() {
    super(1, 1, 2, Directions.VERTICAL_ANTIDIAGONAL, true, 1);
  }
}
