package irvine.oeis.a129;

import irvine.oeis.DistinctCompositionCounts;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a000.A000111;
import irvine.oeis.memory.MemorySequence;

/**
 * A129838 Number of up/down (or down/up) compositions of n into distinct parts.
 * @author Gregory Morse
 */
public class A129838 extends LambdaSequence {

  /** Construct the sequence. */
  public A129838() {
    super(0, new DistinctCompositionCounts().byLength(MemorySequence.cachedSequence(new A000111())::a));
  }
}
