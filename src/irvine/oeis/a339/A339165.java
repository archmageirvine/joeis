package irvine.oeis.a339;

import irvine.oeis.DistinctCompositionCounts;
import irvine.oeis.LambdaSequence;

/**
 * A339165 Number of compositions (ordered partitions) of n into distinct parts, the least being 4.
 * @author Gregory Morse
 */
public class A339165 extends LambdaSequence {

  /** Construct the sequence. */
  public A339165() {
    super(0, new DistinctCompositionCounts().arithmetic(4, 1, 1, true));
  }
}
