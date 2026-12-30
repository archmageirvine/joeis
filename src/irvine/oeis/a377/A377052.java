package irvine.oeis.a377;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A377052 Antidiagonal-sums of the array A377051(n,k) = n-th term of k-th differences of powers of primes.
 * @author Gregory Morse
 */
public class A377052 extends RowSumSequence {

  /** Construct the sequence. */
  public A377052() {
    super(0, new A377051());
  }
}
