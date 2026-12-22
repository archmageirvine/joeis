package irvine.oeis.a325;

import irvine.oeis.FerrersStatistics;
import irvine.oeis.FerrersStatistics.Mode;
import irvine.oeis.LambdaSequence;

/**
 * A325187 Number of integer partitions of n such that the upper-left square of the Young diagram has strictly greater graph-distance from the lower-right boundary than any other square.
 * @author Gregory Morse
 */
public class A325187 extends LambdaSequence {

  /** Construct the sequence. */
  public A325187() {
    super(1, n -> FerrersStatistics.total(Math.toIntExact(n), Mode.UNIQUE_FARTHEST));
  }
}
