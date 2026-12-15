package irvine.oeis.a239;

import irvine.math.partition.PartitionUtils;
import irvine.oeis.PartitionPredicateSequence;

/**
 * A239501
 * @author Gregory Morse
 */
public class A239501 extends PartitionPredicateSequence {

  /** Construct the sequence. */
  public A239501() {
    super(1, false, p -> separates(p, p[0] - PartitionUtils.min(p), 1));
  }
}
