package irvine.oeis.a325;

import irvine.math.partition.PartitionUtils;
import irvine.oeis.HeinzPartitionSequence;

/**
 * A325284 Numbers whose prime indices form an initial interval with a single hole: (1, 2, ..., x, x + 2, ..., m - 1, m), where x can be 0 but must be less than m - 1.
 * @author Gregory Morse
 */
public class A325284 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A325284() {
    super(false, p -> p[0] == PartitionUtils.distinctCount(p) + 1);
  }
}
