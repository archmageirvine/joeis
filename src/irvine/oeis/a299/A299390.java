package irvine.oeis.a299;

import irvine.oeis.KingNeighborArray;

/**
 * A299390 Number of nX5 0..1 arrays with every element equal to 0, 1, 3, 4, 6 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A299390 extends KingNeighborArray {

  /** Construct the sequence. */
  public A299390() {
    super(5, true, 0, 1, 3, 4, 6, 8);
  }
}
