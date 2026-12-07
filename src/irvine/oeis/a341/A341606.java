package irvine.oeis.a341;

import irvine.oeis.triangle.PrimeShiftArray;
import irvine.oeis.triangle.PrimeShiftStatistics;

/**
 * A341606 Square array A(n,k) = A017666(A246278(n,k)), read by falling antidiagonals; denominator of abundancy index as applied onto prime shift array A246278.
 * index as applied onto prime shift array A246278.
 * @author Gregory Morse
 */
public class A341606 extends PrimeShiftArray {

  /** Construct the sequence. */
  public A341606() {
    super(1, f -> PrimeShiftStatistics.abundancy(f).den());
  }
}
