package irvine.oeis.a355;

import irvine.math.function.Functions;
import irvine.oeis.triangle.PrimeShiftArray;
import irvine.oeis.triangle.PrimeShiftStatistics;

/**
 * A355926 Square array A(n,k) = A355442(A246278(n,k)), read by falling antidiagonals.
 * @author Gregory Morse
 */
public class A355926 extends PrimeShiftArray {

  /** Construct the sequence. */
  public A355926() {
    super(1, f -> PrimeShiftStatistics.nextShift(f).gcd(Functions.PRIMORIAL_BASE_EXP.z(f.product())));
  }
}
