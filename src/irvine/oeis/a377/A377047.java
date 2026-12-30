package irvine.oeis.a377;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A377047 Antidiagonal-sums of the array A377046(n,k) = n-th term of k-th differences of nonsquarefree numbers (A013929).
 * @author Gregory Morse
 */
public class A377047 extends RowSumSequence {

  /** Construct the sequence. */
  public A377047() {
    super(1, new A377046());
  }
}
