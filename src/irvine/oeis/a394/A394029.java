package irvine.oeis.a394;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PartitionExtremalPartCounts;

/**
 * A394029 Number of partitions p of n with multiplicity of each part at most 3, satisfying max(p) = 3 * min(p).
 * @author Gregory Morse
 */
public class A394029 extends LambdaSequence {

  /** Construct the sequence. */
  public A394029() {
    super(1, new PartitionExtremalPartCounts(3, 3, m -> 3L * m, true)::a);
  }
}
