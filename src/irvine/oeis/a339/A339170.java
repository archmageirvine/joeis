package irvine.oeis.a339;

import irvine.oeis.DistinctCompositionCounts;
import irvine.oeis.LambdaSequence;

/**
 * A339170 Number of compositions (ordered partitions) of n into distinct parts, the least being 7.
 * @author Gregory Morse
 */
public class A339170 extends LambdaSequence {

  /** Construct the sequence. */
  public A339170() {
    super(0, new DistinctCompositionCounts().arithmetic(7, 1, 1, true));
  }
}
