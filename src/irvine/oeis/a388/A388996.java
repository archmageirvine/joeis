package irvine.oeis.a388;

import irvine.factor.util.PrimeShiftFactors;
import irvine.math.z.Z;
import irvine.oeis.triangle.PrimeShiftArray;
import irvine.oeis.triangle.PrimeShiftStatistics;

/**
 * A388996 Square array A(n,k) = A017666(A389088(n,k)), read by falling antidiagonals; denominator of the abundancy index as applied onto special prime shift array A389088.
 * index as applied onto special prime shift array A389088.
 * @author Gregory Morse
 */
public class A388996 extends PrimeShiftArray {

  /** Construct the sequence. */
  public A388996() {
    super(1, false, k -> Z.valueOf(2 * (k + 1L)), new PrimeShiftFactors(true), f -> PrimeShiftStatistics.abundancy(f).den());
  }
}
