package irvine.oeis.a342;

import irvine.oeis.a341.A341530;
import irvine.oeis.triangle.PrimeShiftArray;
import irvine.oeis.triangle.PrimeShiftStatistics;

/**
 * A342674 Square array A(n,k) = A341530(A246278(n,k)), read by falling antidiagonals; A341530 as applied onto prime shift array A246278.
 * shift array A246278.
 * @author Gregory Morse
 */
public class A342674 extends PrimeShiftArray {

  /** Construct the sequence. */
  public A342674() {
    super(1, PrimeShiftStatistics.of(new A341530()));
  }
}
