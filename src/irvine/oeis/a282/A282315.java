package irvine.oeis.a282;

import irvine.oeis.KingNeighborArray;

/**
 * A282315 Number of nX7 0..1 arrays with no 1 equal to more than four of its king-move neighbors.
 * @author Gregory Morse
 */
public class A282315 extends KingNeighborArray {

  /** Construct the sequence. */
  public A282315() {
    super(7, Directions.KING, 0, 1, 2, 3, 4);
  }
}
