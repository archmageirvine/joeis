package irvine.oeis.a372;

import irvine.oeis.a371.CollatzExpansionArray;

/**
 * A372354 Array read by upward antidiagonals: A(n, k) = A000523(A372282(n, k)), n,k &gt;= 1, where A000523(x) is one less than the number of bits in the binary expansion of x.
 * one less than the number of bits in the binary expansion of x.
 * @author Gregory Morse
 */
public class A372354 extends CollatzExpansionArray {

  /** Construct the sequence. */
  public A372354() {
    super(2, -1, Mode.LOG2);
  }
}
