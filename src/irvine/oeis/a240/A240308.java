package irvine.oeis.a240;

import irvine.math.partition.PartitionUtils;
import irvine.oeis.PartitionPredicateSequence;

/**
 * A240308 Number of partitions p of n such that (maximal multiplicity of the parts of p) &gt;= (number of distinct parts of p).
 * @author Gregory Morse
 */
public class A240308 extends PartitionPredicateSequence {

  /** Construct the sequence. */
  public A240308() {
    super(0, false, p -> multiplicity(p, true) >= PartitionUtils.distinctCount(p));
  }
}
