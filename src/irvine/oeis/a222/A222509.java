package irvine.oeis.a222;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A222509 T(n,k)=Number of nXk 0..1 arrays with exactly floor(nXk/2) elements unequal to at least one horizontal, diagonal or antidiagonal neighbor, with new values introduced in row major 0..1 order.
 * @author Gregory Morse
 */
public class A222509 extends ColorOrbitNeighborArray {

  /** Construct the sequence. */
  public A222509() {
    super(2, Directions.DIAGONAL_ANTIDIAGONAL, false, true);
  }
}
