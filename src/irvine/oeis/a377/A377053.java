package irvine.oeis.a377;

import irvine.oeis.transform.SingleTransformSequence;
import irvine.oeis.triangle.RowSumSequence;

/**
 * A377053 Antidiagonal-sums of the absolute value of the array A377051(n,k) = n-th term of k-th differences of powers of primes.
 * @author Gregory Morse
 */
public class A377053 extends RowSumSequence {

  /** Construct the sequence. */
  public A377053() {
    super(0, new SingleTransformSequence(0, (v, j) -> v.abs(), new A377051()));
  }
}
