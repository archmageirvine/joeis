package irvine.oeis.a372;

import irvine.oeis.triangle.PrimeShiftArray;
import irvine.oeis.triangle.PrimeShiftStatistics;

/**
 * A372563 Square array A(n, k) = A246278(1+n, k) - sigma(A246278(n, k)), read by falling antidiagonals, where A246278 is the prime shift array.
 * A246278 is the prime shift array.
 * @author Gregory Morse
 */
public class A372563 extends PrimeShiftArray {

  /** Construct the sequence. */
  public A372563() {
    super(1, f -> PrimeShiftStatistics.nextShift(f).subtract(f.sigma()));
  }
}
