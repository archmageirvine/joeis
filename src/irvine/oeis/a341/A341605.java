package irvine.oeis.a341;

import irvine.oeis.triangle.PrimeShiftArray;
import irvine.oeis.triangle.PrimeShiftStatistics;

/**
 * A341605 Square array A(n,k) = A017665(A246278(n,k)), read by falling antidiagonals; numerator of the abundancy index as applied onto prime shift array A246278.
 * index as applied onto prime shift array A246278.
 * @author Gregory Morse
 */
public class A341605 extends PrimeShiftArray {

  /** Construct the sequence. */
  public A341605() {
    super(1, f -> PrimeShiftStatistics.abundancy(f).num());
  }
}
