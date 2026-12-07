package irvine.oeis.a339;

import irvine.oeis.DistinctCompositionCounts;
import irvine.oeis.LambdaSequence;

/**
 * A339172 Number of compositions (ordered partitions) of n into distinct parts, the least being 9.
 * @author Gregory Morse
 */
public class A339172 extends LambdaSequence {

  /** Construct the sequence. */
  public A339172() {
    super(0, new DistinctCompositionCounts().arithmetic(9, 1, 1, true));
  }
}
