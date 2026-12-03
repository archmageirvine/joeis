package irvine.oeis.a388;

import irvine.factor.util.FactorSequence;
import irvine.factor.util.PrimeShiftFactors;
import irvine.oeis.memory.MemorySequence;
import irvine.oeis.triangle.PrimeShiftArray;

/**
 * A388993 Square array A(n,k) = A007913(A388981(n, k)), read by descending antidiagonals.
 * @author Gregory Morse
 */
public class A388993 extends PrimeShiftArray {

  /** Construct the sequence. */
  public A388993() {
    super(1, false, MemorySequence.cachedSequence(new A388984())::a, new PrimeShiftFactors(false), FactorSequence::core);
  }
}
