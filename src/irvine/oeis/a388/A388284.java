package irvine.oeis.a388;

import irvine.math.q.Q;
import irvine.oeis.triangle.PrimeShiftArray;

/**
 * A388284 Square array A(n, k) = A388283(A246278(n, k)), read by falling antidiagonals. Numerator of (3*n-sigma(n))/n, as applied to the prime shift array.
 * (3*n-sigma(n))/n, as applied to the prime shift array.
 * @author Gregory Morse
 */
public class A388284 extends PrimeShiftArray {

  /** Construct the sequence. */
  public A388284() {
    super(1, f -> new Q(f.product().multiply(3).subtract(f.sigma()), f.product()).num());
  }
}
