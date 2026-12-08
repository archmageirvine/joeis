package irvine.oeis.a394;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PartitionExtremalPartCounts;

/**
 * A394021 Number of partitions p of n with multiplicity of each part at most 2, satisfying max(p) &lt;= 2 * min(p).
 * @author Gregory Morse
 */
public class A394021 extends LambdaSequence {

  /** Construct the sequence. */
  public A394021() {
    super(1, new PartitionExtremalPartCounts(2, 2, m -> 2L * m, false)::a);
  }
}
