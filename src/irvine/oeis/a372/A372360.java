package irvine.oeis.a372;

import irvine.oeis.a371.CollatzExpansionArray;

/**
 * A372360 Array read by upward antidiagonals: A(n, k) = A000120(A372361(n, k)), n,k &gt;= 1; Binary weights of terms of arrays A372359 and A372361.
 * terms of arrays A372359 and A372361.
 * @author Gregory Morse
 */
public class A372360 extends CollatzExpansionArray {

  /** Construct the sequence. */
  public A372360() {
    super(2, -1, Mode.XOR_WEIGHT);
  }
}
