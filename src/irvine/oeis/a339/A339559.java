package irvine.oeis.a339;

import irvine.math.graph.GraphicalPartition;
import irvine.math.graph.GraphicalPartition.Kind;
import irvine.math.partition.IntegerPartition;
import irvine.oeis.LambdaSequence;

/**
 * A339559 Number of integer partitions of n that have an even number of parts and cannot be partitioned into distinct pairs of distinct parts, i.e., that are not the multiset union of any set of edges.
 * @author Gregory Morse
 */
public class A339559 extends LambdaSequence {

  /** Construct the sequence. */
  public A339559() {
    super(0, n -> IntegerPartition.count(Math.toIntExact(n),
      d -> GraphicalPartition.pairedParts(d, Kind.NON_SIMPLE)));
  }
}
