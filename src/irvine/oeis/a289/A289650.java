package irvine.oeis.a289;

import irvine.oeis.array.BinaryBoundary;

/**
 * A289650 Number of n X 7 0..1 arrays with the number of 1's horizontally, antidiagonally or vertically adjacent to some 0 two less than the number of 0's adjacent to some 1.
 * @author Gregory Morse
 */
public class A289650 extends BinaryBoundary {

  /** Construct the sequence. */
  public A289650() {
    super(7, 2, true, true, false, true);
  }
}
