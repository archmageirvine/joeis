package irvine.oeis.a341;

import irvine.oeis.triangle.PrimeShiftArray;
import irvine.oeis.triangle.PrimeShiftStatistics;

/**
 * A341627 Square array A(n,k) = A341527(A246278(n,k)), read by falling antidiagonals; Denominators of the columnwise first quotients of A341605/A341606.
 * columnwise first quotients of A341605/A341606.
 * @author Gregory Morse
 */
public class A341627 extends PrimeShiftArray {

  /** Construct the sequence. */
  public A341627() {
    super(1, PrimeShiftStatistics.of(new A341527()));
  }
}
