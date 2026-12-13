package irvine.oeis.a297;

import irvine.oeis.base.LongestBinaryRunArray;

/**
 * A297932 Rectangular array, by antidiagonals: row n gives the numbers whose base-2 digits d(m), d(m-1),...,d(0) having n as maximal run-length of 0's.
 * @author Gregory Morse
 */
public class A297932 extends LongestBinaryRunArray {

  /** Construct the sequence. */
  public A297932() {
    super(0, 0);
  }
}
