package irvine.oeis.a339;

import irvine.oeis.DistinctCompositionCounts;
import irvine.oeis.LambdaSequence;

/**
 * A339059 Number of compositions (ordered partitions) of n into distinct parts congruent to 1 mod 4.
 * @author Gregory Morse
 */
public class A339059 extends LambdaSequence {

  /** Construct the sequence. */
  public A339059() {
    super(0, new DistinctCompositionCounts().arithmetic(1, 4, 1, false));
  }
}
