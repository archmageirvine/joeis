package irvine.oeis.a388;

import irvine.factor.util.FactorSequence;
import irvine.factor.util.PrimeShiftFactors;
import irvine.oeis.memory.MemorySequence;
import irvine.oeis.triangle.PrimeShiftArray;

/**
 * A388981 Prime-shift array whose initial row is A388984, read by descending antidiagonals.
 * @author Gregory Morse
 */
public class A388981 extends PrimeShiftArray {

  /** Construct the sequence. */
  public A388981() {
    super(1, false, MemorySequence.cachedSequence(new A388984())::a, new PrimeShiftFactors(false), FactorSequence::product);
  }
}
