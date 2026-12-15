package irvine.oeis.a393;

import irvine.math.partition.PartitionUtils;
import irvine.oeis.PartitionPredicateSequence;

/**
 * A393320
 * @author Gregory Morse
 */
public class A393320 extends PartitionPredicateSequence {

  /** Construct the sequence. */
  public A393320() {
    super(1, false, p -> multiplicity(p, true) <= 2L * PartitionUtils.min(p));
  }
}
