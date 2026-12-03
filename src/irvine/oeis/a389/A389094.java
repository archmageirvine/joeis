package irvine.oeis.a389;

import irvine.factor.util.PrimeShiftFactors;
import irvine.math.z.Z;
import irvine.oeis.triangle.PrimeShiftArray;

/**
 * A389094 Square array, A(n, k) = A009194(A389088(n, k)), read by descending antidiagonals.
 * @author Gregory Morse
 */
public class A389094 extends PrimeShiftArray {

  /** Construct the sequence. */
  public A389094() {
    super(1, false, k -> Z.valueOf(2 * (k + 1L)), new PrimeShiftFactors(true), f -> f.product().gcd(f.sigma()));
  }
}
