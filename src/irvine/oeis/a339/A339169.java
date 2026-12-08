package irvine.oeis.a339;

import irvine.oeis.DistinctCompositionCounts;
import irvine.oeis.LambdaSequence;

/**
 * A339169 Number of compositions (ordered partitions) of n into distinct parts, the least being 6.
 * @author Gregory Morse
 */
public class A339169 extends LambdaSequence {

  /** Construct the sequence. */
  public A339169() {
    super(0, new DistinctCompositionCounts().arithmetic(6, 1, 1, true));
  }
}
