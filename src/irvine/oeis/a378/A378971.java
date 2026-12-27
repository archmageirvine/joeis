package irvine.oeis.a378;

import irvine.oeis.transform.SingleTransformSequence;
import irvine.oeis.triangle.RowSumSequence;

/**
 * A378971 Antidiagonal-sums of absolute value of the array A378622(n,k) = n-th term of k-th differences of strict partition numbers (A000009).
 * @author Gregory Morse
 */
public class A378971 extends RowSumSequence {

  /** Construct the sequence. */
  public A378971() {
    super(0, new SingleTransformSequence(0, (a, n) -> a.abs(), new A378622()));
  }
}
