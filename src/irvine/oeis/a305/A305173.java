package irvine.oeis.a305;

import irvine.oeis.KingNeighborArray;

/**
 * A305173 Number of nX6 0..1 arrays with every element unequal to 2, 3, 4, 6 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A305173 extends KingNeighborArray {

  /** Construct the sequence. */
  public A305173() {
    super(6, false, 2, 3, 4, 6, 7);
  }
}
