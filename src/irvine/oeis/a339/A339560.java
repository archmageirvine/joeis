package irvine.oeis.a339;

import irvine.math.graph.GraphicalPartition;
import irvine.math.graph.GraphicalPartition.Kind;
import irvine.math.partition.IntegerPartition;
import irvine.oeis.LambdaSequence;

/**
 * A339560 Number of integer partitions of n that can be partitioned into distinct pairs of distinct parts, i.e., into a set of edges.
 * @author Gregory Morse
 */
public class A339560 extends LambdaSequence {

  /** Construct the sequence. */
  public A339560() {
    super(0, n -> IntegerPartition.count(Math.toIntExact(n),
      d -> GraphicalPartition.pairedParts(d, Kind.SIMPLE)));
  }
}
