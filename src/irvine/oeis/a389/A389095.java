package irvine.oeis.a389;

import irvine.factor.util.PrimeShiftFactors;
import irvine.math.z.Z;
import irvine.oeis.triangle.PrimeShiftArray;
import irvine.oeis.triangle.PrimeShiftStatistics;

/**
 * A389095 Square array, A(n, k) = A007814(A389093(n, k)), read by descending antidiagonals.
 * @author Gregory Morse
 */
public class A389095 extends PrimeShiftArray {

  /** Construct the sequence. */
  public A389095() {
    super(1, false, k -> Z.valueOf(2 * (k + 1L)), new PrimeShiftFactors(true), PrimeShiftStatistics::sigmaValuation);
  }
}
