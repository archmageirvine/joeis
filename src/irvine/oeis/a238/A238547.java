package irvine.oeis.a238;

import irvine.math.partition.PartitionUtils;
import irvine.oeis.PartitionPredicateSequence;

/**
 * A238547
 * @author Gregory Morse
 */
public class A238547 extends PartitionPredicateSequence {

  /** Construct the sequence. */
  public A238547() {
    super(1, false, p -> PartitionUtils.isPart(p, p.length - PartitionUtils.min(p)));
  }
}
