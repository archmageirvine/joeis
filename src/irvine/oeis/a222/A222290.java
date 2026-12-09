package irvine.oeis.a222;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A222290 T(n,k)=Number of nXk 0..1 arrays with exactly floor(nXk/2) elements unequal to at least one horizontal or vertical neighbor, with new values introduced in row major 0..1 order.
 * @author Gregory Morse
 */
public class A222290 extends ColorOrbitNeighborArray {

  /** Construct the sequence. */
  public A222290() {
    super(2, Directions.VERTICAL, false, true);
  }
}
