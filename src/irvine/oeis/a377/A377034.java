package irvine.oeis.a377;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A377034 Antidiagonal-sums of the array A377033(n,k) = n-th term of the k-th differences of the composite numbers (A002808).
 * @author Gregory Morse
 */
public class A377034 extends RowSumSequence {

  /** Construct the sequence. */
  public A377034() {
    super(1, new A377033());
  }
}
