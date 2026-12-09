package irvine.oeis.a222;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A222906 T(n,k)=Number of nXk 0..3 arrays with no more than floor(nXk/2) elements unequal to at least one horizontal or antidiagonal neighbor, with new values introduced in row major 0..3 order.
 * @author Gregory Morse
 */
public class A222906 extends ColorOrbitNeighborArray {

  /** Construct the sequence. */
  public A222906() {
    super(4, Directions.HORIZONTAL_ANTIDIAGONAL, false, false);
  }
}
