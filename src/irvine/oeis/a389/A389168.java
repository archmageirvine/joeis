package irvine.oeis.a389;

import irvine.factor.util.PrimeShiftFactors;
import irvine.oeis.a388.A388984;
import irvine.oeis.memory.MemorySequence;
import irvine.oeis.triangle.PrimeShiftArray;
import irvine.oeis.triangle.PrimeShiftStatistics;

/**
 * A389168 Square array A(n,k) = A388978(A388981(n, k)), read by descending antidiagonals.
 * @author Gregory Morse
 */
public class A389168 extends PrimeShiftArray {

  /** Construct the sequence. */
  public A389168() {
    super(1, false, MemorySequence.cachedSequence(new A388984())::a, new PrimeShiftFactors(false), PrimeShiftStatistics::leftCrossProduct);
  }
}
