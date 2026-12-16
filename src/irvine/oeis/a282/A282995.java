package irvine.oeis.a282;

import irvine.oeis.KingNeighborArray;

/**
 * A282995 Number of nX7 0..1 arrays with no 1 equal to more than one of its horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A282995 extends KingNeighborArray {

  /** Construct the sequence. */
  public A282995() {
    super(7, Directions.VERTICAL, 0, 1);
  }
}
