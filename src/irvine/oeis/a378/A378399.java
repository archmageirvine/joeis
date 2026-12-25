package irvine.oeis.a378;

import irvine.oeis.a006.A006337;
import irvine.oeis.base.InverseRunLengthArray;

/**
 * A378399 Rectangular array read by descending antidiagonals: (row 1) = u, and for n &gt;= 2, (row  n) = u-inverse runlength sequence of u, where u = A006337 (a Beatty difference sequence). See Comments.
 * @author Gregory Morse
 */
public class A378399 extends InverseRunLengthArray {

  /** Construct the sequence. */
  public A378399() {
    super(new A006337());
  }
}
