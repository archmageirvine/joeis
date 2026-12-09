package irvine.oeis.a222;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A222522 T(n,k)=Number of nXk 0..3 arrays with exactly floor(nXk/2) elements unequal to at least one king-move neighbor, with new values introduced in row major 0..3 order.
 * @author Gregory Morse
 */
public class A222522 extends ColorOrbitNeighborArray {

  /** Construct the sequence. */
  public A222522() {
    super(4, Directions.KING, false, true);
  }
}
