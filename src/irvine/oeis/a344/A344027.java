package irvine.oeis.a344;

import irvine.factor.util.FactorSequence;
import irvine.oeis.triangle.PrimeShiftArray;

/**
 * A344027 Arithmetic derivative applied to prime shift array: Square array A(n,k) = A003415(A246278(n,k)), read by falling antidiagonals.
 * falling antidiagonals.
 * @author Gregory Morse
 */
public class A344027 extends PrimeShiftArray {

  /** Construct the sequence. */
  public A344027() {
    super(1, FactorSequence::arithmeticDerivative);
  }
}
