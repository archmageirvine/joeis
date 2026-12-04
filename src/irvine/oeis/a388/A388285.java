package irvine.oeis.a388;

import irvine.oeis.triangle.PrimeShiftArray;

/**
 * A388285 Square array A(n, k) = 3*A246278(n, k) - sigma(A246278(n, k)), read by falling antidiagonals. A033885(n) = 3*n-sigma(n) as applied to the prime shift array.
 * = 3*n-sigma(n) as applied to the prime shift array.
 * @author Gregory Morse
 */
public class A388285 extends PrimeShiftArray {

  /** Construct the sequence. */
  public A388285() {
    super(1, f -> f.product().multiply(3).subtract(f.sigma()));
  }
}
