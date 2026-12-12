package irvine.oeis.a339;

import irvine.math.graph.GraphicalPartition;
import irvine.math.graph.GraphicalPartition.Kind;
import irvine.math.partition.IntegerPartition;
import irvine.oeis.LambdaSequence;

/**
 * A339655 Number of non-loop-graphical integer partitions of 2n.
 * @author Gregory Morse
 */
public class A339655 extends LambdaSequence {

  /** Construct the sequence. */
  public A339655() {
    super(0, n -> IntegerPartition.count(Math.toIntExact(2L * n),
      d -> GraphicalPartition.matches(d, Kind.NON_LOOPS)));
  }
}
