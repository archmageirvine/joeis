package irvine.oeis.a376;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A376683 Antidiagonal-sums of the array A376682(n,k) = n-th term of the k-th differences of the noncomposite numbers (A008578).
 * @author Gregory Morse
 */
public class A376683 extends RowSumSequence {

  /** Construct the sequence. */
  public A376683() {
    super(0, new A376682());
  }
}
