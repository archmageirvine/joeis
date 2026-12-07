package irvine.oeis.a299;

import irvine.oeis.KingNeighborArray;

/**
 * A299812 Number of nX6 0..1 arrays with every element equal to 0, 1, 3, 4, 5, 6 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A299812 extends KingNeighborArray {

  /** Construct the sequence. */
  public A299812() {
    super(6, true, 0, 1, 3, 4, 5, 6, 8);
  }
}
