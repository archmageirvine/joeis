package irvine.oeis.a222;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A222649 T(n,k)=Number of nXk 0..2 arrays with no more than floor(nXk/2) elements unequal to at least one horizontal, vertical or antidiagonal neighbor, with new values introduced in row major 0..2 order.
 * @author Gregory Morse
 */
public class A222649 extends ColorOrbitNeighborArray {

  /** Construct the sequence. */
  public A222649() {
    super(3, Directions.VERTICAL_ANTIDIAGONAL, false, false);
  }
}
