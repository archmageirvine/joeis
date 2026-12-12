package irvine.oeis.a338;

import irvine.math.graph.GraphicalPartition;
import irvine.math.graph.GraphicalPartition.Kind;
import irvine.math.partition.IntegerPartition;
import irvine.oeis.LambdaSequence;

/**
 * A338914 Number of integer partitions of n of even length whose greatest multiplicity is at most half their length.
 * @author Gregory Morse
 */
public class A338914 extends LambdaSequence {

  /** Construct the sequence. */
  public A338914() {
    super(0, n -> IntegerPartition.count(Math.toIntExact(n),
      d -> GraphicalPartition.pairedParts(d, Kind.MULTI)));
  }
}
