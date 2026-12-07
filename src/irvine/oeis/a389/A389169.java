package irvine.oeis.a389;

import irvine.factor.util.PrimeShiftFactors;
import irvine.oeis.a388.A388984;
import irvine.oeis.memory.MemorySequence;
import irvine.oeis.triangle.PrimeShiftArray;
import irvine.oeis.triangle.PrimeShiftStatistics;

/**
 * A389169 Square array A(n,k) = A388979(A388981(n, k)), read by descending antidiagonals.
 * @author Gregory Morse
 */
public class A389169 extends PrimeShiftArray {

  /** Construct the sequence. */
  public A389169() {
    super(1, false, MemorySequence.cachedSequence(new A388984())::a, new PrimeShiftFactors(false), PrimeShiftStatistics::rightCrossProduct);
  }
}
