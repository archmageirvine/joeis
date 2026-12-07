package irvine.oeis.a339;

import irvine.oeis.DistinctCompositionCounts;
import irvine.oeis.LambdaSequence;

/**
 * A339087 Number of compositions (ordered partitions) of n into distinct parts congruent to 4 mod 5.
 * @author Gregory Morse
 */
public class A339087 extends LambdaSequence {

  /** Construct the sequence. */
  public A339087() {
    super(0, new DistinctCompositionCounts().arithmetic(4, 5, 1, false));
  }
}
