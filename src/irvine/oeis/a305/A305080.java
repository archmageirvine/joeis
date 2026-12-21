package irvine.oeis.a305;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.math.partition.DistinctPartsPartition;
import irvine.math.partition.PartitionConnectivity;
import irvine.oeis.LambdaSequence;

/**
 * A305080 Number of connected strict integer partitions of n with pairwise indivisible and squarefree parts.
 * @author Gregory Morse
 */
public class A305080 extends LambdaSequence {

  /** Construct the sequence. */
  public A305080() {
    super(1, n -> DistinctPartsPartition.count(Math.toIntExact(n), p -> PartitionConnectivity.antichain(p, false) && PartitionConnectivity.connected(p) && Arrays.stream(p).allMatch(v -> Functions.MOBIUS.i(v) != 0)));
  }
}
