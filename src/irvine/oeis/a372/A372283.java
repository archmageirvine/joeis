package irvine.oeis.a372;

import irvine.oeis.a371.CollatzExpansionArray;

/**
 * A372283 Array read by upward antidiagonals: A(n, k) = R(A(n-1, k)) for n &gt; 1, k &gt;= 1; A(1, k) = 2*k-1, where Reduced Collatz function R(n) gives the odd part of 3n+1.
 * where Reduced Collatz function R(n) gives the odd part of 3n+1.
 * @author Gregory Morse
 */
public class A372283 extends CollatzExpansionArray {

  /** Construct the sequence. */
  public A372283() {
    super(2, -1, Mode.REDUCED);
  }
}
