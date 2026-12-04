package irvine.oeis.a379;

import irvine.oeis.triangle.PrimeShiftArray;

/**
 * A379008 Square array A(n, k) = A294898(A246278(n, k)), read by falling antidiagonals; Difference A005187(n)-A000203(n) applied to the prime shift array.
 * A005187(n)-A000203(n) applied to the prime shift array.
 * @author Gregory Morse
 */
public class A379008 extends PrimeShiftArray {

  /** Construct the sequence. */
  public A379008() {
    super(1, f -> f.product().multiply2().subtract(f.product().bitCount()).subtract(f.sigma()));
  }
}
