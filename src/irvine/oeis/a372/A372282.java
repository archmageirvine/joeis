package irvine.oeis.a372;

import irvine.oeis.a371.CollatzExpansionArray;

/**
 * A372282 Array read by upward antidiagonals: A(n, k) = A371094(A(n-1, k)) for n &gt; 1, k &gt;= 1; A(1, k) = 2*k-1.
 * 2*k-1.
 * @author Gregory Morse
 */
public class A372282 extends CollatzExpansionArray {

  /** Construct the sequence. */
  public A372282() {
    super(2, -1, Mode.VALUE);
  }
}
