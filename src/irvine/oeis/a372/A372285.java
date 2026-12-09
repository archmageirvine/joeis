package irvine.oeis.a372;

import irvine.oeis.a371.CollatzExpansionArray;

/**
 * A372285 Array read by upward antidiagonals: A(n,k) is the number of terms of A086893 in the interval [b(n, k), b(n+1, k)], n,k &gt;= 1, where b = A372282.
 * b(n+1, k)], n,k &gt;= 1, where b = A372282.
 * @author Gregory Morse
 */
public class A372285 extends CollatzExpansionArray {

  /** Construct the sequence. */
  public A372285() {
    super(2, -1, Mode.INTERVAL);
  }
}
