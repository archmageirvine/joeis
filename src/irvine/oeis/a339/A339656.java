package irvine.oeis.a339;

import irvine.math.graph.GraphicalPartition;
import irvine.math.graph.GraphicalPartition.Kind;
import irvine.math.partition.IntegerPartition;
import irvine.oeis.LambdaSequence;

/**
 * A339656 Number of loop-graphical integer partitions of 2n.
 * @author Gregory Morse
 */
public class A339656 extends LambdaSequence {

  /** Construct the sequence. */
  public A339656() {
    super(0, n -> IntegerPartition.count(Math.toIntExact(2L * n),
      d -> GraphicalPartition.matches(d, Kind.LOOPS)));
  }
}
