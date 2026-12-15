package irvine.oeis.a240;

import irvine.math.partition.IntegerPartition;
import irvine.oeis.PartitionPredicateSequence;

/**
 * A240730
 * @author Gregory Morse
 */
public class A240730 extends PartitionPredicateSequence {

  /** Construct the sequence. */
  public A240730() {
    super(1, false, p -> multiplicity(p, false) <= multiplicity(IntegerPartition.dual(p), false));
  }
}
