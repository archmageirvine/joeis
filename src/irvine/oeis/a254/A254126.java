package irvine.oeis.a254;

import irvine.oeis.recur.GeneratingFunctionSequence;

/**
 * A254126 The number of tilings of a 5 X n rectangle using integer length rectangles with at least one length of size 1, i.e., tiles are 1 X 1, 1 X 2, ..., 1 X n, 2 X 1, 3 X 1, 4 X 1, 5 X 1.
 * @author Gregory Morse
 */
public class A254126 extends GeneratingFunctionSequence {

  /** Construct the sequence. */
  public A254126() {
    super(0, new long[] {1, -58, 799, -4041, 8286, -7357, 2660, -312}, new long[] {1, -74, 1450, -10672, 34214, -50814, 34671, -9772, 936});
  }
}
