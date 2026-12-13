package irvine.oeis.a297;

import irvine.oeis.base.LongestBinaryRunArray;

/**
 * A297769 Rectangular array read by antidiagonals: row n gives the numbers whose base-2 digits d(m), d(m-1), ..., d(0) have maximal run-length n.
 * @author Gregory Morse
 */
public class A297769 extends LongestBinaryRunArray {

  /** Construct the sequence. */
  public A297769() {
    super(-1, 1);
  }
}
