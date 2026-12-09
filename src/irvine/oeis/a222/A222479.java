package irvine.oeis.a222;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A222479 T(n,k)=Number of nXk 0..3 arrays with no more than floor(nXk/2) elements unequal to at least one king- move neighbor, with new values introduced in row major 0..3 order.
 * @author Gregory Morse
 */
public class A222479 extends ColorOrbitNeighborArray {

  /** Construct the sequence. */
  public A222479() {
    super(4, Directions.KING, false, false);
  }
}
