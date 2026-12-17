package irvine.oeis.a289;

import irvine.oeis.array.BinaryBoundary;

/**
 * A289646 Number of n X 3 0..1 arrays with the number of 1's horizontally, antidiagonally or vertically adjacent to some 0 two less than the number of 0's adjacent to some 1.
 * @author Gregory Morse
 */
public class A289646 extends BinaryBoundary {

  /** Construct the sequence. */
  public A289646() {
    super(3, 2, true, true, false, true);
  }
}
