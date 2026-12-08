package irvine.oeis.a372;

import irvine.oeis.a371.CollatzExpansionArray;

/**
 * A372287 Array read by upward antidiagonals: A(n, k) = A371092(A372283(n, k)), n,k &gt;= 1.
 * @author Gregory Morse
 */
public class A372287 extends CollatzExpansionArray {

  /** Construct the sequence. */
  public A372287() {
    super(2, -1, Mode.ODD_INDEX);
  }
}
