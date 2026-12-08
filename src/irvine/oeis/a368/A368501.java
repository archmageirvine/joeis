package irvine.oeis.a368;

import irvine.oeis.DistinctCompositionCounts;
import irvine.oeis.LambdaSequence;

/**
 * A368501 Number of compositions (ordered partitions) of n into distinct parts not greater than n/2.
 * @author Gregory Morse
 */
public class A368501 extends LambdaSequence {

  /** Construct the sequence. */
  public A368501() {
    super(0, new DistinctCompositionCounts().halfBounded());
  }
}
