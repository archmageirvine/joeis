package irvine.oeis.a378;

import irvine.oeis.triangle.PrimeShiftArray;

/**
 * A378979 Square array A(n, k) = 2*A246278(n, k) - sigma(A246278(n, k)), read by falling antidiagonals. Deficiency applied to the prime shift array.
 * applied to the prime shift array.
 * @author Gregory Morse
 */
public class A378979 extends PrimeShiftArray {

  /** Construct the sequence. */
  public A378979() {
    super(1, f -> f.product().multiply2().subtract(f.sigma()));
  }
}
