package irvine.oeis.a205;

import irvine.oeis.BinaryNeighborBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A205186 Number of (n+1) X (n+1) 0..1 arrays with the number of clockwise edge increases in every 2 X 2 subblock differing from each horizontal or vertical neighbor.
 * @author Gregory Morse
 */
public class A205186 extends ArraySelector {

  /** Construct the sequence. */
  public A205186() {
    super(1, new BinaryNeighborBlockArray(), 1, 1, n -> new int[] {n, n}, true);
  }
}
