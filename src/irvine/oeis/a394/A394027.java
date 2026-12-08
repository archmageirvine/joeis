package irvine.oeis.a394;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PartitionExtremalPartCounts;

/**
 * A394027 Number of partitions p of n with multiplicity of each part at most 3, satisfying max(p) = 2 * min(p).
 * @author Gregory Morse
 */
public class A394027 extends LambdaSequence {

  /** Construct the sequence. */
  public A394027() {
    super(1, new PartitionExtremalPartCounts(3, 3, m -> 2L * m, true)::a);
  }
}
