package irvine.oeis.a240;

import irvine.math.partition.PartitionUtils;
import irvine.oeis.PartitionPredicateSequence;

/**
 * A240309
 * @author Gregory Morse
 */
public class A240309 extends PartitionPredicateSequence {

  /** Construct the sequence. */
  public A240309() {
    super(0, false, p -> multiplicity(p, true) > PartitionUtils.distinctCount(p));
  }
}
