package irvine.oeis.a378;

import irvine.oeis.a006.A006338;
import irvine.oeis.base.InverseRunLengthArray;

/**
 * A378401 Rectangular array read by descending antidiagonals: (row 1) = u, and for n &gt;= 2, (row  n) = u-inverse runlength sequence of u, where u = A006338. See Comments.
 * @author Gregory Morse
 */
public class A378401 extends InverseRunLengthArray {

  /** Construct the sequence. */
  public A378401() {
    super(new A006338());
  }
}
