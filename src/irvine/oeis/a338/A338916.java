package irvine.oeis.a338;

import irvine.math.graph.GraphicalPartition;
import irvine.math.graph.GraphicalPartition.Kind;
import irvine.math.partition.IntegerPartition;
import irvine.oeis.LambdaSequence;

/**
 * A338916 Number of integer partitions of n that can be partitioned into distinct pairs of (possibly equal) parts.
 * @author Gregory Morse
 */
public class A338916 extends LambdaSequence {

  /** Construct the sequence. */
  public A338916() {
    super(0, n -> IntegerPartition.count(Math.toIntExact(n),
      d -> GraphicalPartition.pairedParts(d, Kind.LOOPS)));
  }
}
