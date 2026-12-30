package irvine.oeis.a377;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A377039 Antidiagonal-sums of the array A377038(n,k) = n-th term of k-th differences of squarefree numbers (A005117).
 * @author Gregory Morse
 */
public class A377039 extends RowSumSequence {

  /** Construct the sequence. */
  public A377039() {
    super(0, new A377038());
  }
}
