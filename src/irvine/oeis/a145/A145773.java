package irvine.oeis.a145;

import irvine.oeis.NeighborColorCountArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A145773 Number of n X n binary arrays with all ones connected only either two adjacent vertically or two adjacent horizontally.
 * horizontally.
 * @author Gregory Morse
 */
public class A145773 extends ArraySelector {

  /** Construct the sequence. */
  public A145773() {
    super(0, new NeighborColorCountArray(0, 0, 0, 2, 1), 0, n -> new int[] {n, n});
  }
}
