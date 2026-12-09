package irvine.oeis.a222;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A222541 T(n,k)=Number of nXk 0..1 arrays with no more than floor(nXk/2) elements unequal to at least one horizontal, diagonal or antidiagonal neighbor, with new values introduced in row major 0..1 order.
 * @author Gregory Morse
 */
public class A222541 extends ColorOrbitNeighborArray {

  /** Construct the sequence. */
  public A222541() {
    super(2, Directions.DIAGONAL_ANTIDIAGONAL, false, false);
  }
}
