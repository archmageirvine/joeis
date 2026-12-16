package irvine.oeis.a240;

import irvine.math.partition.PartitionUtils;
import irvine.oeis.PartitionPredicateSequence;

/**
 * A240498 Number of partitions p of n such that the multiplicity of min(p)*max(p)  is a part.
 * @author Gregory Morse
 */
public class A240498 extends PartitionPredicateSequence {

  /** Construct the sequence. */
  public A240498() {
    super(0, false, p -> hasMultiplicity(p, (long) p[0] * PartitionUtils.min(p)));
  }
}
