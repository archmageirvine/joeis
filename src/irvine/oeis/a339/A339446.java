package irvine.oeis.a339;

import irvine.oeis.DistinctCompositionCounts;
import irvine.oeis.LambdaSequence;

/**
 * A339446 Number of compositions (ordered partitions) of n into distinct parts such that the smallest part is equal to the number of parts.
 * to the number of parts.
 * @author Gregory Morse
 */
public class A339446 extends LambdaSequence {

  /** Construct the sequence. */
  public A339446() {
    super(1, new DistinctCompositionCounts()::minimumEqualsLength);
  }
}
