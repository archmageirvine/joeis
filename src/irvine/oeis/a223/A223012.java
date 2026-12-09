package irvine.oeis.a223;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A223012 T(n,k)=Number of nXk 0..1 arrays with no more than floor(nXk/2) elements unequal to at least one horizontal or antidiagonal neighbor, with new values introduced in row major 0..1 order.
 * @author Gregory Morse
 */
public class A223012 extends ColorOrbitNeighborArray {

  /** Construct the sequence. */
  public A223012() {
    super(2, Directions.HORIZONTAL_ANTIDIAGONAL, false, false);
  }
}
