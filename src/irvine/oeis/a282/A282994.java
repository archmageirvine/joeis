package irvine.oeis.a282;

import irvine.oeis.KingNeighborArray;

/**
 * A282994 Number of nX6 0..1 arrays with no 1 equal to more than one of its horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A282994 extends KingNeighborArray {

  /** Construct the sequence. */
  public A282994() {
    super(6, Directions.VERTICAL, 0, 1);
  }
}
