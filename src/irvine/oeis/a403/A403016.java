package irvine.oeis.a403;

import irvine.oeis.DistinctCompositionCounts;
import irvine.oeis.LambdaSequence;

/**
 * A403016 Number of compositions (ordered partitions) of n into distinct parts such that (greatest part) - (least part) = number of parts.
 * part) = number of parts.
 * @author Gregory Morse
 */
public class A403016 extends LambdaSequence {

  /** Construct the sequence. */
  public A403016() {
    super(1, DistinctCompositionCounts::rangeEqualsLength);
  }
}
