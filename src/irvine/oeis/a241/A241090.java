package irvine.oeis.a241;

import irvine.math.partition.PartitionUtils;
import irvine.oeis.PartitionPredicateSequence;

/**
 * A241090
 * @author Gregory Morse
 */
public class A241090 extends PartitionPredicateSequence {

  /** Construct the sequence. */
  public A241090() {
    super(0, true, p -> PartitionUtils.multiCount(p) == PartitionUtils.count(p, 1));
  }
}
