package irvine.oeis.a208;

import irvine.oeis.DistanceTwoBinaryGrid;

/**
 * A208118 T(n,k)=Number of nXk 0..1 arrays avoiding 0 0 0 and 0 1 0 horizontally and 0 0 1 and 0 1 1 vertically.
 * @author Gregory Morse
 */
public class A208118 extends DistanceTwoBinaryGrid {

  /** Construct the sequence. */
  public A208118() {
    super(1, 1, 1, false, true);
  }
}
