package irvine.oeis.a337;

import irvine.oeis.DistinctCompositionCounts;
import irvine.oeis.LambdaSequence;

/**
 * A337547 Number of compositions (ordered partitions) of n into distinct parts congruent to 1 mod 3.
 * @author Gregory Morse
 */
public class A337547 extends LambdaSequence {

  /** Construct the sequence. */
  public A337547() {
    super(0, new DistinctCompositionCounts().arithmetic(1, 3, 1, false));
  }
}
