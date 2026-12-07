package irvine.oeis.a339;

import irvine.oeis.DistinctCompositionCounts;
import irvine.oeis.LambdaSequence;

/**
 * A339166 Number of compositions (ordered partitions) of n into distinct parts, the least being 5.
 * @author Gregory Morse
 */
public class A339166 extends LambdaSequence {

  /** Construct the sequence. */
  public A339166() {
    super(0, new DistinctCompositionCounts().arithmetic(5, 1, 1, true));
  }
}
