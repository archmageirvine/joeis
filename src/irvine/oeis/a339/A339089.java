package irvine.oeis.a339;

import irvine.oeis.DistinctCompositionCounts;
import irvine.oeis.LambdaSequence;

/**
 * A339089 Number of compositions (ordered partitions) of n into distinct parts congruent to 5 mod 6.
 * @author Gregory Morse
 */
public class A339089 extends LambdaSequence {

  /** Construct the sequence. */
  public A339089() {
    super(0, new DistinctCompositionCounts().arithmetic(5, 6, 1, false));
  }
}
