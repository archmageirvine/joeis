package irvine.oeis.a355;

import irvine.factor.util.FactorSequence;
import irvine.oeis.triangle.PrimeShiftArray;

/**
 * A355927 Square array A(n, k) = sigma(A246278(n, k)), read by falling antidiagonals.
 * @author Gregory Morse
 */
public class A355927 extends PrimeShiftArray {

  /** Construct the sequence. */
  public A355927() {
    super(1, FactorSequence::sigma);
  }
}
