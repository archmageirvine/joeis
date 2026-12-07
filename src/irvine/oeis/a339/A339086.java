package irvine.oeis.a339;

import irvine.oeis.DistinctCompositionCounts;
import irvine.oeis.LambdaSequence;

/**
 * A339086 Number of compositions (ordered partitions) of n into distinct parts congruent to 1 mod 5.
 * @author Gregory Morse
 */
public class A339086 extends LambdaSequence {

  /** Construct the sequence. */
  public A339086() {
    super(0, new DistinctCompositionCounts().arithmetic(1, 5, 1, false));
  }
}
