package irvine.oeis.a305;

import irvine.oeis.KingNeighborArray;

/**
 * A305521 Number of nX6 0..1 arrays with every element unequal to 0, 1, 2, 3, 4 or 5 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A305521 extends KingNeighborArray {

  /** Construct the sequence. */
  public A305521() {
    super(6, false, 0, 1, 2, 3, 4, 5);
  }
}
