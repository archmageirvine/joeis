package irvine.oeis.a222;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A222853 T(n,k)=Number of nXk 0..2 arrays with no more than floor(nXk/2) elements equal to at least one horizontal or vertical neighbor, with new values introduced in row major 0..2 order.
 * @author Gregory Morse
 */
public class A222853 extends ColorOrbitNeighborArray {

  /** Construct the sequence. */
  public A222853() {
    super(3, Directions.VERTICAL, true, false);
  }
}
