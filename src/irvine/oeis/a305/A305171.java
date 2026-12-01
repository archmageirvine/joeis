package irvine.oeis.a305;

import irvine.oeis.KingNeighborArray;

/**
 * A305171 Number of nX4 0..1 arrays with every element unequal to 2, 3, 4, 6 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A305171 extends KingNeighborArray {

  /** Construct the sequence. */
  public A305171() {
    super(4, false, 2, 3, 4, 6, 7);
  }
}
