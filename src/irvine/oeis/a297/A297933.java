package irvine.oeis.a297;

import irvine.oeis.base.LongestBinaryRunArray;

/**
 * A297933 Rectangular array, by antidiagonals: Row n gives the numbers whose base-2 digits d(m), d(m-1), ..., d(0) having n as maximal run-length of 1's.
 * @author Gregory Morse
 */
public class A297933 extends LongestBinaryRunArray {

  /** Construct the sequence. */
  public A297933() {
    super(1, 1);
  }
}
