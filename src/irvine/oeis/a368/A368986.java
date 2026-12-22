package irvine.oeis.a368;

import irvine.oeis.FerrersStatistics;
import irvine.oeis.FerrersStatistics.Mode;
import irvine.oeis.LambdaSequence;

/**
 * A368986 a(n) = sum of the origin-to-boundary graph-distances of all partitions of n.
 * @author Gregory Morse
 */
public class A368986 extends LambdaSequence {

  /** Construct the sequence. */
  public A368986() {
    super(0, n -> FerrersStatistics.total(Math.toIntExact(n), Mode.MINIMUM));
  }
}
