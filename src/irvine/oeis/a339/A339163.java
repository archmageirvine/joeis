package irvine.oeis.a339;

import irvine.oeis.DistinctCompositionCounts;
import irvine.oeis.LambdaSequence;

/**
 * A339163 Number of compositions (ordered partitions) of n into distinct parts, the least being 2.
 * @author Gregory Morse
 */
public class A339163 extends LambdaSequence {

  /** Construct the sequence. */
  public A339163() {
    super(0, new DistinctCompositionCounts().arithmetic(2, 1, 1, true));
  }
}
