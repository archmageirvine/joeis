package irvine.oeis.a339;

import irvine.oeis.DistinctCompositionCounts;
import irvine.oeis.LambdaSequence;

/**
 * A339060 Number of compositions (ordered partitions) of n into distinct parts congruent to 3 mod 4.
 * @author Gregory Morse
 */
public class A339060 extends LambdaSequence {

  /** Construct the sequence. */
  public A339060() {
    super(0, new DistinctCompositionCounts().arithmetic(3, 4, 1, false));
  }
}
