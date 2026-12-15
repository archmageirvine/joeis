package irvine.oeis.a392;

import irvine.math.partition.PartitionUtils;
import irvine.oeis.PartitionPredicateSequence;

/**
 * A392919
 * @author Gregory Morse
 */
public class A392919 extends PartitionPredicateSequence {

  /** Construct the sequence. */
  public A392919() {
    super(1, false, p -> multiplicity(p, true) <= PartitionUtils.min(p));
  }
}
