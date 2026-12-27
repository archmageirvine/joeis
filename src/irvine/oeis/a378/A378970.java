package irvine.oeis.a378;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A378970 Antidiagonal-sums of the array A378622(n,k) = n-th term of k-th differences of strict partition numbers (A000009).
 * @author Gregory Morse
 */
public class A378970 extends RowSumSequence {

  /** Construct the sequence. */
  public A378970() {
    super(0, new A378622());
  }
}
