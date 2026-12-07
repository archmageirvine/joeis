package irvine.oeis.a304;

import irvine.oeis.KingNeighborArray;

/**
 * A304064 Number of nX7 0..1 arrays with every element unequal to 2, 3, 4 or 5 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A304064 extends KingNeighborArray {

  /** Construct the sequence. */
  public A304064() {
    super(7, false, 2, 3, 4, 5);
  }
}
