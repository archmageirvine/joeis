package irvine.oeis.a388;

import irvine.factor.util.PrimeShiftFactors;
import irvine.math.z.Z;
import irvine.oeis.triangle.PrimeShiftArray;
import irvine.oeis.triangle.PrimeShiftStatistics;

/**
 * A388995 Square array A(n,k) = A017665(A389088(n,k)), read by falling antidiagonals; numerator of the abundancy index as applied onto special prime shift array A389088.
 * index as applied onto special prime shift array A389088.
 * @author Gregory Morse
 */
public class A388995 extends PrimeShiftArray {

  /** Construct the sequence. */
  public A388995() {
    super(1, false, k -> Z.valueOf(2 * (k + 1L)), new PrimeShiftFactors(true), f -> PrimeShiftStatistics.abundancy(f).num());
  }
}
