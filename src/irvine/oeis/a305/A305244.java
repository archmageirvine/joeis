package irvine.oeis.a305;

import irvine.oeis.KingNeighborArray;

/**
 * A305244 Number of nX7 0..1 arrays with every element unequal to 0, 1, 2, 4 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A305244 extends KingNeighborArray {

  /** Construct the sequence. */
  public A305244() {
    super(7, false, 0, 1, 2, 4, 8);
  }
}
