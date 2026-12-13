package irvine.oeis.a231;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A231343 T(n,k)=Number of (n+1)X(k+1) 0..3 arrays with no element unequal to a strict majority of its horizontal and vertical neighbors, with values 0..3 introduced in row major order.
 * @author Gregory Morse
 */
public class A231343 extends ColorOrbitNeighborArray {

  /** Construct the sequence. */
  public A231343() {
    super(1, 2, 4, Directions.VERTICAL, false, 0);
  }
}
