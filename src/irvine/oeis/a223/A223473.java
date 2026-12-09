package irvine.oeis.a223;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A223473 T(n,k)=Number of nXk 0..2 arrays with no more than floor(nXk/2) elements equal to at least one king-move neighbor, with new values introduced in row major 0..2 order.
 * @author Gregory Morse
 */
public class A223473 extends ColorOrbitNeighborArray {

  /** Construct the sequence. */
  public A223473() {
    super(3, Directions.KING, true, false);
  }
}
