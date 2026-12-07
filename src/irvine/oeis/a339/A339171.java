package irvine.oeis.a339;

import irvine.oeis.DistinctCompositionCounts;
import irvine.oeis.LambdaSequence;

/**
 * A339171 Number of compositions (ordered partitions) of n into distinct parts, the least being 8.
 * @author Gregory Morse
 */
public class A339171 extends LambdaSequence {

  /** Construct the sequence. */
  public A339171() {
    super(0, new DistinctCompositionCounts().arithmetic(8, 1, 1, true));
  }
}
