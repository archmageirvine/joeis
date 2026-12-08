package irvine.oeis.a394;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PartitionExtremalPartCounts;

/**
 * A394026 Number of partitions p of n with multiplicity of each part at most 2, satisfying max(p) = 2 * min(p).
 * @author Gregory Morse
 */
public class A394026 extends LambdaSequence {

  /** Construct the sequence. */
  public A394026() {
    super(1, new PartitionExtremalPartCounts(2, 2, m -> 2L * m, true)::a);
  }
}
