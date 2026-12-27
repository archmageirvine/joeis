package irvine.oeis.a378;

import irvine.oeis.a175.A175804;
import irvine.oeis.transform.SingleTransformSequence;
import irvine.oeis.triangle.RowSumSequence;

/**
 * A378621 Antidiagonal-sums of absolute value of the array A175804(n,k) = n-th term of k-th differences of partition numbers (A000041).
 * @author Gregory Morse
 */
public class A378621 extends RowSumSequence {

  /** Construct the sequence. */
  public A378621() {
    super(0, new SingleTransformSequence(0, (a, n) -> a.abs(), new A175804()));
  }
}
