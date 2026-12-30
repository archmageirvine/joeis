package irvine.oeis.a377;

import irvine.oeis.transform.SingleTransformSequence;
import irvine.oeis.triangle.RowSumSequence;

/**
 * A377048 Antidiagonal-sums of the absolute value of the array A377046(n,k) = n-th term of k-th differences of nonsquarefree numbers (A013929).
 * @author Gregory Morse
 */
public class A377048 extends RowSumSequence {

  /** Construct the sequence. */
  public A377048() {
    super(1, new SingleTransformSequence(0, (v, j) -> v.abs(), new A377046()));
  }
}
