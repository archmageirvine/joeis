package irvine.oeis.a238;

import irvine.math.partition.PartitionUtils;
import irvine.oeis.PartitionPredicateSequence;

/**
 * A238548
 * @author Gregory Morse
 */
public class A238548 extends PartitionPredicateSequence {

  /** Construct the sequence. */
  public A238548() {
    super(1, false, p -> !PartitionUtils.isPart(p, p.length - PartitionUtils.min(p)));
  }
}
