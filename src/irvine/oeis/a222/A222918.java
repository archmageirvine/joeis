package irvine.oeis.a222;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A222918 T(n,k)=Number of nXk 0..2 arrays with exactly floor(nXk/2) elements equal to at least one horizontal, vertical or antidiagonal neighbor, with new values introduced in row major 0..2 order.
 * @author Gregory Morse
 */
public class A222918 extends ColorOrbitNeighborArray {

  /** Construct the sequence. */
  public A222918() {
    super(3, Directions.VERTICAL_ANTIDIAGONAL, true, true);
  }
}
