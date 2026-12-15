package irvine.oeis.a394;

import irvine.math.partition.PartitionUtils;
import irvine.oeis.PartitionPredicateSequence;

/**
 * A394323
 * @author Gregory Morse
 */
public class A394323 extends PartitionPredicateSequence {

  /** Construct the sequence. */
  public A394323() {
    super(1, false, p -> multiplicity(p, false) >= 2L * PartitionUtils.min(p));
  }
}
