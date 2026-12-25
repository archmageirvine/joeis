package irvine.oeis.a322;

import irvine.math.partition.PartitionHypergraphCuts;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A322401 Number of strict integer partitions of n with edge-connectivity 1.
 * @author Gregory Morse
 */
public class A322401 extends LambdaSequence {
  /** Construct the sequence. */
  public A322401() {
    super(0, n -> n == 0 ? Z.ZERO : PartitionHypergraphCuts.distribution(Math.toIntExact(n), false, true)[1]);
  }
}
