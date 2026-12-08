package irvine.oeis.a394;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PartitionExtremalPartCounts;

/**
 * A394022 Number of partitions p of n with multiplicity of each part at most 3, satisfying max(p) &lt;= 2 * min(p).
 * @author Gregory Morse
 */
public class A394022 extends LambdaSequence {

  /** Construct the sequence. */
  public A394022() {
    super(1, new PartitionExtremalPartCounts(3, 3, m -> 2L * m, false)::a);
  }
}
