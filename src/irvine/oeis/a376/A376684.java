package irvine.oeis.a376;

import irvine.oeis.transform.SingleTransformSequence;
import irvine.oeis.triangle.RowSumSequence;

/**
 * A376684 Antidiagonal-sums of the absolute value of the array A376682(n,k) = n-th term of the k-th differences of the noncomposite numbers (A008578).
 * @author Gregory Morse
 */
public class A376684 extends RowSumSequence {

  /** Construct the sequence. */
  public A376684() {
    super(0, new SingleTransformSequence(0, (a, n) -> a.abs(), new A376682()));
  }
}
