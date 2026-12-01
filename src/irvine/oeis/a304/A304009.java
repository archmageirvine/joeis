package irvine.oeis.a304;

import irvine.oeis.KingNeighborArray;

/**
 * A304009 Number of nX7 0..1 arrays with every element unequal to 0, 2, 3 or 5 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A304009 extends KingNeighborArray {

  /** Construct the sequence. */
  public A304009() {
    super(7, false, 0, 2, 3, 5);
  }
}
