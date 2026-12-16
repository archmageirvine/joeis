package irvine.oeis.a282;

import irvine.oeis.KingNeighborArray;

/**
 * A282397 Number of nX6 0..1 arrays with no 1 equal to more than three of its king-move neighbors.
 * @author Gregory Morse
 */
public class A282397 extends KingNeighborArray {

  /** Construct the sequence. */
  public A282397() {
    super(6, Directions.KING, 0, 1, 2, 3);
  }
}
