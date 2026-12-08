package irvine.oeis.a403;

import irvine.oeis.DistinctCompositionCounts;
import irvine.oeis.LambdaSequence;

/**
 * A403017 Number of compositions (ordered partitions) of n into distinct parts such that (greatest part) - (least part) &gt;= number of parts.
 * part) &gt;= number of parts.
 * @author Gregory Morse
 */
public class A403017 extends LambdaSequence {

  /** Construct the sequence. */
  public A403017() {
    super(1, new DistinctCompositionCounts().rangeAtLeastLength());
  }
}
