package irvine.oeis.a222;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A222722 T(n,k)=Number of nXk 0..3 arrays with exactly floor(nXk/2) elements equal to at least one horizontal, vertical or antidiagonal neighbor, with new values introduced in row major 0..3 order.
 * @author Gregory Morse
 */
public class A222722 extends ColorOrbitNeighborArray {

  /** Construct the sequence. */
  public A222722() {
    super(4, Directions.VERTICAL_ANTIDIAGONAL, true, true);
  }
}
