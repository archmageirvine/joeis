package irvine.oeis.a365;

import irvine.math.partition.PartitionUtils;
import irvine.oeis.PartitionPredicateSequence;

/**
 * A365616 a(n) = number of partitions p of n such that the greatest multiplicity of the parts of p is not a part of p.
 * @author Gregory Morse
 */
public class A365616 extends PartitionPredicateSequence {

  /** Construct the sequence. */
  public A365616() {
    super(0, true, p -> !PartitionUtils.isPart(p, multiplicity(p, true)));
  }
}
