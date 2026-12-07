package irvine.oeis.a254;

import irvine.oeis.recur.GeneratingFunctionSequence;

/**
 * A254126 The number of tilings of a 5 X n rectangle using integer length rectangles with at least one length of size 1, i.e., tiles are 1 X 1, 1 X 2, ..., 1 X n, 2 X 1, 3 X 1, 4 X 1, 5 X 1.
 * O.g.f.: (1 - 58*x + 799*x^2 - 4041*x^3 + 8286*x^4 - 7357*x^5 + 2660*x^6 - 312*x^7)/(1 - 74*x + 1450*x^2 - 10672*x^3 + 34214*x^4 - 50814*x^5 + 34671*x^6 - 9772*x^7 + 936*x^8).
 * @author Gregory Morse
 */
public class A254126 extends GeneratingFunctionSequence {

  /** Construct the sequence. */
  public A254126() {
    super(0, new long[] {1, -58, 799, -4041, 8286, -7357, 2660, -312}, new long[] {1, -74, 1450, -10672, 34214, -50814, 34671, -9772, 936});
  }
}
