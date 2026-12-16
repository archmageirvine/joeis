package irvine.oeis.a282;

import irvine.oeis.KingNeighborArray;

/**
 * A282646 Number of nX7 0..1 arrays with no 1 equal to more than one of its king-move neighbors.
 * @author Gregory Morse
 */
public class A282646 extends KingNeighborArray {

  /** Construct the sequence. */
  public A282646() {
    super(7, Directions.KING, 0, 1);
  }
}
