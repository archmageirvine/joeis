package irvine.oeis.a240;

import irvine.math.partition.IntegerPartition;
import irvine.oeis.PartitionPredicateSequence;

/**
 * A240726
 * @author Gregory Morse
 */
public class A240726 extends PartitionPredicateSequence {

  /** Construct the sequence. */
  public A240726() {
    super(1, false, p -> multiplicity(p, true) < multiplicity(IntegerPartition.dual(p), true));
  }
}
