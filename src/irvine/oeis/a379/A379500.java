package irvine.oeis.a379;

import irvine.oeis.triangle.PrimeShiftArray;
import irvine.oeis.triangle.PrimeShiftStatistics;

/**
 * A379500 Square array A(n, k) = A249670(A246278(n, k)), read by falling antidiagonals; A249670(n) = A017665(n)*A017666(n), applied to the prime shift array.
 * A017665(n)*A017666(n), applied to the prime shift array.
 * @author Gregory Morse
 */
public class A379500 extends PrimeShiftArray {

  /** Construct the sequence. */
  public A379500() {
    super(1, f -> PrimeShiftStatistics.abundancy(f).num().multiply(PrimeShiftStatistics.abundancy(f).den()));
  }
}
