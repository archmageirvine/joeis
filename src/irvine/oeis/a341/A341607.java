package irvine.oeis.a341;

import irvine.math.function.Functions;
import irvine.oeis.triangle.PrimeShiftArray;
import irvine.oeis.triangle.PrimeShiftStatistics;

/**
 * A341607 Square array A(n,k) = A006530(A017666(A246278(n,k))), read by falling antidiagonals.
 * @author Gregory Morse
 */
public class A341607 extends PrimeShiftArray {

  /** Construct the sequence. */
  public A341607() {
    super(1, f -> Functions.GPF.z(PrimeShiftStatistics.abundancy(f).den()));
  }
}
