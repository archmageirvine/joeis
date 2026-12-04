package irvine.oeis.a379;

import irvine.factor.util.FactorSequence;
import irvine.oeis.triangle.PrimeShiftArray;

/**
 * A379010 Square array A(n, k) = phi(A246278(n, k)), read by falling antidiagonals; Euler totient function applied to the prime shift array.
 * to the prime shift array.
 * @author Gregory Morse
 */
public class A379010 extends PrimeShiftArray {

  /** Construct the sequence. */
  public A379010() {
    super(1, FactorSequence::phi);
  }
}
