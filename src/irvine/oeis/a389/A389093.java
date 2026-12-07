package irvine.oeis.a389;

import irvine.factor.util.FactorSequence;
import irvine.factor.util.PrimeShiftFactors;
import irvine.math.z.Z;
import irvine.oeis.triangle.PrimeShiftArray;

/**
 * A389093 Square array, A(n, k) = sigma(A389088(n, k)), read by descending antidiagonals.
 * @author Gregory Morse
 */
public class A389093 extends PrimeShiftArray {

  /** Construct the sequence. */
  public A389093() {
    super(1, false, k -> Z.valueOf(2 * (k + 1L)), new PrimeShiftFactors(true), FactorSequence::sigma);
  }
}
