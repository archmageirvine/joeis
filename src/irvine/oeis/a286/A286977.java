package irvine.oeis.a286;

import irvine.oeis.array.BinaryBoundary;

/**
 * A286977 Number of n X 6 0..1 arrays with the number of 1's horizontally or vertically adjacent to some 0 two less than the number of 0's adjacent to some 1.
 * @author Gregory Morse
 */
public class A286977 extends BinaryBoundary {

  /** Construct the sequence. */
  public A286977() {
    super(6, 2, true, true, false, false);
  }
}
