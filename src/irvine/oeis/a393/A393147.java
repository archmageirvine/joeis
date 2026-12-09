package irvine.oeis.a393;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PartitionExtremalPartCounts;

/**
 * A393147 Number of partitions p of n with max(p) &lt;= 3*min(p), where the multiplicity of min(p) is 1 or 2 and all other parts are distinct.
 * all other parts are distinct.
 * @author Gregory Morse
 */
public class A393147 extends LambdaSequence {

  /** Construct the sequence. */
  public A393147() {
    super(1, new PartitionExtremalPartCounts(1, 2, m -> 3L * m, false)::a);
  }
}
