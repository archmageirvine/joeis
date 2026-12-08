package irvine.oeis.a372;

import irvine.oeis.a371.CollatzExpansionArray;

/**
 * A372359 Array read by upward antidiagonals: A(n, k) = A372358(A372282(n, k)), n,k &gt;= 1.
 * @author Gregory Morse
 */
public class A372359 extends CollatzExpansionArray {

  /** Construct the sequence. */
  public A372359() {
    super(2, -1, Mode.XOR);
  }
}
