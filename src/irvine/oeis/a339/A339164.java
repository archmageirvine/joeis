package irvine.oeis.a339;

import irvine.oeis.DistinctCompositionCounts;
import irvine.oeis.LambdaSequence;

/**
 * A339164 Number of compositions (ordered partitions) of n into distinct parts, the least being 3.
 * @author Gregory Morse
 */
public class A339164 extends LambdaSequence {

  /** Construct the sequence. */
  public A339164() {
    super(0, new DistinctCompositionCounts().arithmetic(3, 1, 1, true));
  }
}
