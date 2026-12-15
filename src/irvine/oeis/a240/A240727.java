package irvine.oeis.a240;

import irvine.math.partition.IntegerPartition;
import irvine.oeis.PartitionPredicateSequence;

/**
 * A240727
 * @author Gregory Morse
 */
public class A240727 extends PartitionPredicateSequence {

  /** Construct the sequence. */
  public A240727() {
    super(1, false, p -> multiplicity(p, true) <= multiplicity(IntegerPartition.dual(p), true));
  }
}
