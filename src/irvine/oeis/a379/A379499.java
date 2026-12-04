package irvine.oeis.a379;

import irvine.oeis.triangle.PrimeShiftArray;

/**
 * A379499 Square array A(n, k) = A064987(A246278(n, k)), read by falling antidiagonals; A064987(n) = n*sigma(n), applied to the prime shift array.
 * applied to the prime shift array.
 * @author Gregory Morse
 */
public class A379499 extends PrimeShiftArray {

  /** Construct the sequence. */
  public A379499() {
    super(1, f -> f.product().multiply(f.sigma()));
  }
}
