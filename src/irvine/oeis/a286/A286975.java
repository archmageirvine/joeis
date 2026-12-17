package irvine.oeis.a286;

import irvine.oeis.array.BinaryBoundary;

/**
 * A286975 Number of n X 4 0..1 arrays with the number of 1's horizontally or vertically adjacent to some 0 two less than the number of 0's adjacent to some 1.
 * @author Gregory Morse
 */
public class A286975 extends BinaryBoundary {

  /** Construct the sequence. */
  public A286975() {
    super(4, 2, true, true, false, false);
  }
}
