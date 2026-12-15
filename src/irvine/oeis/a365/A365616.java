package irvine.oeis.a365;

import irvine.math.partition.PartitionUtils;
import irvine.oeis.PartitionPredicateSequence;

/**
 * A365616
 * @author Gregory Morse
 */
public class A365616 extends PartitionPredicateSequence {

  /** Construct the sequence. */
  public A365616() {
    super(0, true, p -> !PartitionUtils.isPart(p, multiplicity(p, true)));
  }
}
