package irvine.oeis.a286;

import irvine.oeis.array.BinaryBoundary;

/**
 * A286210 Number of n X 2 0..1 arrays with the number of 1's king-move adjacent to some 0 two less than the number of 0's adjacent to some 1.
 * @author Gregory Morse
 */
public class A286210 extends BinaryBoundary {

  /** Construct the sequence. */
  public A286210() {
    super(2, 2, true, true, true, true);
  }
}
