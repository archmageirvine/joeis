package irvine.oeis.a339;

import irvine.oeis.DistinctCompositionCounts;
import irvine.oeis.LambdaSequence;

/**
 * A339088 Number of compositions (ordered partitions) of n into distinct parts congruent to 1 mod 6.
 * @author Gregory Morse
 */
public class A339088 extends LambdaSequence {

  /** Construct the sequence. */
  public A339088() {
    super(0, new DistinctCompositionCounts().arithmetic(1, 6, 1, false));
  }
}
