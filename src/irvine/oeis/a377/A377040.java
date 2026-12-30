package irvine.oeis.a377;

import irvine.oeis.transform.SingleTransformSequence;
import irvine.oeis.triangle.RowSumSequence;

/**
 * A377040 Antidiagonal-sums of absolute value of the array A377038(n,k) = n-th term of k-th differences of squarefree numbers (A005117).
 * @author Gregory Morse
 */
public class A377040 extends RowSumSequence {

  /** Construct the sequence. */
  public A377040() {
    super(0, new SingleTransformSequence(0, (v, j) -> v.abs(), new A377038()));
  }
}
