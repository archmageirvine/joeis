package irvine.oeis.a341;

import irvine.oeis.triangle.PrimeShiftArray;
import irvine.oeis.triangle.PrimeShiftStatistics;

/**
 * A341626 Square array A(n,k) = A341526(A246278(n,k)), read by falling antidiagonals; Numerators of the columnwise first quotients of A341605/A341606.
 * first quotients of A341605/A341606.
 * @author Gregory Morse
 */
public class A341626 extends PrimeShiftArray {

  /** Construct the sequence. */
  public A341626() {
    super(1, PrimeShiftStatistics.of(new A341526()));
  }
}
