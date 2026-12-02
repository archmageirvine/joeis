package irvine.oeis.a202;

import irvine.oeis.DistanceTwoBinaryGrid;

/**
 * A202100 Square array read by antidiagonals: T(n,k) = Number of (n+2) X (k+2) binary arrays avoiding patterns 001 and 011 in rows and columns.
 * @author Gregory Morse
 */
public class A202100 extends DistanceTwoBinaryGrid {

  /** Construct the sequence. */
  public A202100() {
    super(1, 3, 3, true, true);
  }
}
