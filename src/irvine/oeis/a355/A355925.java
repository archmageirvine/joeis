package irvine.oeis.a355;

import irvine.oeis.triangle.PrimeShiftArray;

/**
 * A355925 Square array A(n, k) = A009194(A246278(n, k)), read by falling antidiagonals.
 * @author Gregory Morse
 */
public class A355925 extends PrimeShiftArray {

  /** Construct the sequence. */
  public A355925() {
    super(1, f -> f.product().gcd(f.sigma()));
  }
}
