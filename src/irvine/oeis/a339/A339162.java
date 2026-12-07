package irvine.oeis.a339;

import irvine.oeis.DistinctCompositionCounts;
import irvine.oeis.LambdaSequence;

/**
 * A339162 Number of compositions (ordered partitions) of n into distinct parts, the least being 1.
 * @author Gregory Morse
 */
public class A339162 extends LambdaSequence {

  /** Construct the sequence. */
  public A339162() {
    super(0, new DistinctCompositionCounts().arithmetic(1, 1, 1, true));
  }
}
