package irvine.oeis.a222;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A222747 T(n,k)=Number of nXk 0..3 arrays with exactly floor(nXk/2) elements equal to at least one horizontal or antidiagonal neighbor, with new values introduced in row major 0..3 order.
 * @author Gregory Morse
 */
public class A222747 extends ColorOrbitNeighborArray {

  /** Construct the sequence. */
  public A222747() {
    super(4, Directions.HORIZONTAL_ANTIDIAGONAL, true, true);
  }
}
