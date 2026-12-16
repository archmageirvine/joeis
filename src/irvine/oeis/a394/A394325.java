package irvine.oeis.a394;

import irvine.oeis.PartitionPredicateSequence;

/**
 * A394325 Number of partitions p of n such that (minimal multiplicity of the parts of p) &gt;= 2 * (maximal part of p).
 * @author Gregory Morse
 */
public class A394325 extends PartitionPredicateSequence {

  /** Construct the sequence. */
  public A394325() {
    super(1, false, p -> multiplicity(p, false) >= 2L * p[0]);
  }
}
