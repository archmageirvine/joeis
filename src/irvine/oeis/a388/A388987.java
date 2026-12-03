package irvine.oeis.a388;

import irvine.factor.util.PrimeShiftFactors;
import irvine.oeis.memory.MemorySequence;
import irvine.oeis.triangle.PrimeShiftArray;
import irvine.oeis.triangle.PrimeShiftStatistics;

/**
 * A388987 Square array A(n,k) = A326127(A388981(n, k)), read by descending antidiagonals.
 * @author Gregory Morse
 */
public class A388987 extends PrimeShiftArray {

  /** Construct the sequence. */
  public A388987() {
    super(1, false, MemorySequence.cachedSequence(new A388984())::a, new PrimeShiftFactors(false), PrimeShiftStatistics::properWithoutCore);
  }
}
