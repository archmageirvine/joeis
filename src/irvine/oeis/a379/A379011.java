package irvine.oeis.a379;

import irvine.oeis.triangle.PrimeShiftArray;

/**
 * A379011 Square array A(n, k) = 2*phi(A246278(n, k)) - A246278(n, k), read by falling antidiagonals; A083254, (2*phi(n)-n), applied to the prime shift array.
 * (2*phi(n)-n), applied to the prime shift array.
 * @author Gregory Morse
 */
public class A379011 extends PrimeShiftArray {

  /** Construct the sequence. */
  public A379011() {
    super(1, f -> f.phi().multiply2().subtract(f.product()));
  }
}
