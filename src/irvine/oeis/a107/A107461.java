package irvine.oeis.a107;

import irvine.oeis.DistinctCompositionCounts;
import irvine.oeis.LambdaSequence;

/**
 * A107461 Number of gap-free compositions of n into distinct parts, cf. A107428.
 * @author Gregory Morse
 */
public class A107461 extends LambdaSequence {

  /** Construct the sequence. */
  public A107461() {
    super(1, DistinctCompositionCounts::gapFree);
  }
}
