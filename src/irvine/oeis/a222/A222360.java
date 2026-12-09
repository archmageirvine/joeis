package irvine.oeis.a222;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A222360 T(n,k)=Number of nXk 0..1 arrays with no more than floor(nXk/2) elements unequal to at least one king- move neighbor, with new values introduced in row major 0..1 order.
 * @author Gregory Morse
 */
public class A222360 extends ColorOrbitNeighborArray {

  /** Construct the sequence. */
  public A222360() {
    super(2, Directions.KING, false, false);
  }
}
