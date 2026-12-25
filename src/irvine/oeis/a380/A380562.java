package irvine.oeis.a380;

import irvine.oeis.a006.A006337;
import irvine.oeis.base.InverseRunLengthArray;

/**
 * A380562 Rectangular array R read by descending antidiagonals: (row 1) = (R(1,k)) = (A006337(k)), k &gt;= 1; (row n+1) = inverse runlength sequence of row n; and R(n,1) = (1, 2, 2, 1, 2, 2, 1, 2, 2, ...) = (A130196(n)) for n &gt;= 1. See Comments.
 * @author Gregory Morse
 */
public class A380562 extends InverseRunLengthArray {

  /** Construct the sequence. */
  public A380562() {
    super(new A006337(), 1, 2, 2);
  }
}
