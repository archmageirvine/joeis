package irvine.oeis.a240;

import irvine.math.partition.IntegerPartition;
import irvine.oeis.PartitionPredicateSequence;

/**
 * A240726 Number of partitions p of n such that m(p) &lt; m(c(p)), where m = maximal multiplicity of parts, and c = conjugate.
 * @author Gregory Morse
 */
public class A240726 extends PartitionPredicateSequence {

  /** Construct the sequence. */
  public A240726() {
    super(1, false, p -> multiplicity(p, true) < multiplicity(IntegerPartition.dual(p), true));
  }
}
