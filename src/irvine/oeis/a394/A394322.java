package irvine.oeis.a394;

import irvine.math.partition.PartitionUtils;
import irvine.oeis.PartitionPredicateSequence;

/**
 * A394322
 * @author Gregory Morse
 */
public class A394322 extends PartitionPredicateSequence {

  /** Construct the sequence. */
  public A394322() {
    super(1, false, p -> multiplicity(p, false) >= PartitionUtils.min(p));
  }
}
