package irvine.oeis.a388;

import irvine.factor.util.PrimeShiftFactors;
import irvine.oeis.memory.MemorySequence;
import irvine.oeis.triangle.PrimeShiftArray;

/**
 * A388988 Square array A(n,k) = A326128(A388981(n, k)), read by descending antidiagonals.
 * @author Gregory Morse
 */
public class A388988 extends PrimeShiftArray {

  /** Construct the sequence. */
  public A388988() {
    super(1, false, MemorySequence.cachedSequence(new A388984())::a, new PrimeShiftFactors(false), f -> f.product().subtract(f.core()));
  }
}
