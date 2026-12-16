package irvine.oeis.a282;

import irvine.oeis.KingNeighborArray;

/**
 * A282314 Number of nX6 0..1 arrays with no 1 equal to more than four of its king-move neighbors.
 * @author Gregory Morse
 */
public class A282314 extends KingNeighborArray {

  /** Construct the sequence. */
  public A282314() {
    super(6, Directions.KING, 0, 1, 2, 3, 4);
  }
}
