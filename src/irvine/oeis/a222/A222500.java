package irvine.oeis.a222;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A222500 T(n,k)=Number of nXk 0..3 arrays with exactly floor(nXk/2) elements unequal to at least one horizontal, diagonal or antidiagonal neighbor, with new values introduced in row major 0..3 order.
 * @author Gregory Morse
 */
public class A222500 extends ColorOrbitNeighborArray {

  /** Construct the sequence. */
  public A222500() {
    super(4, Directions.DIAGONAL_ANTIDIAGONAL, false, true);
  }
}
