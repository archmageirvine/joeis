package irvine.oeis.a341;

import irvine.math.function.Functions;
import irvine.oeis.triangle.PrimeShiftArray;
import irvine.oeis.triangle.PrimeShiftStatistics;

/**
 * A341608 Square array A(n,k) = A341524(A246278(n,k)), read by falling antidiagonals; number of prime factors (with mult.) in the denominator of abundancy index as applied onto prime shift array A246278.
 * mult.) in the denominator of abundancy index as applied onto prime shift array A246278.
 * @author Gregory Morse
 */
public class A341608 extends PrimeShiftArray {

  /** Construct the sequence. */
  public A341608() {
    super(1, f -> Functions.BIG_OMEGA.z(PrimeShiftStatistics.abundancy(f).den()));
  }
}
