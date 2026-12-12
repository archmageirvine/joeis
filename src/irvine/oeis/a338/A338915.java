package irvine.oeis.a338;

import irvine.math.graph.GraphicalPartition;
import irvine.math.graph.GraphicalPartition.Kind;
import irvine.math.partition.IntegerPartition;
import irvine.oeis.LambdaSequence;

/**
 * A338915 Number of integer partitions of n that have an even number of parts and cannot be partitioned into distinct pairs of not necessarily distinct parts.
 * @author Gregory Morse
 */
public class A338915 extends LambdaSequence {

  /** Construct the sequence. */
  public A338915() {
    super(0, n -> IntegerPartition.count(Math.toIntExact(n),
      d -> GraphicalPartition.pairedParts(d, Kind.NON_LOOPS)));
  }
}
