package irvine.oeis.a376;

import irvine.oeis.a095.A095195;
import irvine.oeis.transform.SingleTransformSequence;
import irvine.oeis.triangle.RowSumSequence;

/**
 * A376681 Row sums of the absolute value of the array A095195(n, k) = n-th term of the k-th differences of the prime numbers (A000040).
 * @author Gregory Morse
 */
public class A376681 extends RowSumSequence {

  /** Construct the sequence. */
  public A376681() {
    super(1, new SingleTransformSequence(1, (a, n) -> a.abs(), new A095195()));
  }
}
