package irvine.oeis.a365;

import irvine.math.partition.PartitionUtils;
import irvine.oeis.PartitionPredicateSequence;

/**
 * A365615
 * @author Gregory Morse
 */
public class A365615 extends PartitionPredicateSequence {

  /** Construct the sequence. */
  public A365615() {
    super(0, true, p -> !PartitionUtils.isPart(p, multiplicity(p, false)));
  }
}
