package irvine.oeis.a372;

import irvine.oeis.a371.CollatzExpansionArray;

/**
 * A372353 Array read by upward antidiagonals: A(n, k) = A372352(A372282(n, k)), n,k &gt;= 1.
 * @author Gregory Morse
 */
public class A372353 extends CollatzExpansionArray {

  /** Construct the sequence. */
  public A372353() {
    super(2, -1, Mode.FLOOR_DIFFERENCE);
  }
}
