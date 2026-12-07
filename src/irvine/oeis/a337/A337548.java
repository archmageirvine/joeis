package irvine.oeis.a337;

import irvine.oeis.DistinctCompositionCounts;
import irvine.oeis.LambdaSequence;

/**
 * A337548 Number of compositions (ordered partitions) of n into distinct parts congruent to 2 mod 3.
 * @author Gregory Morse
 */
public class A337548 extends LambdaSequence {

  /** Construct the sequence. */
  public A337548() {
    super(0, new DistinctCompositionCounts().arithmetic(2, 3, 1, false));
  }
}
