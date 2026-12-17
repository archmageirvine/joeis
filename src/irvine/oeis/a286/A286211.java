package irvine.oeis.a286;

import irvine.oeis.array.BinaryBoundary;

/**
 * A286211 Number of n X 3 0..1 arrays with the number of 1's king-move adjacent to some 0 two less than the number of 0's adjacent to some 1.
 * @author Gregory Morse
 */
public class A286211 extends BinaryBoundary {

  /** Construct the sequence. */
  public A286211() {
    super(3, 2, true, true, true, true);
  }
}
