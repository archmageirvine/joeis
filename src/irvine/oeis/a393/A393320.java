package irvine.oeis.a393;

import irvine.math.partition.PartitionUtils;
import irvine.oeis.PartitionPredicateSequence;

/**
 * A393320 Number of partitions p of n such that (maximal multiplicity of the parts of p) &lt;= 2 * (minimal part of p).
 * @author Gregory Morse
 */
public class A393320 extends PartitionPredicateSequence {

  /** Construct the sequence. */
  public A393320() {
    super(1, false, p -> multiplicity(p, true) <= 2L * PartitionUtils.min(p));
  }
}
