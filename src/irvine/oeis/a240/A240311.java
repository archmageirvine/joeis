package irvine.oeis.a240;

import irvine.oeis.PartitionPredicateSequence;

/**
 * A240311 Number of partitions p of n such that (maximal multiplicity of the parts of p) &lt;= (maximal part of p).
 * @author Gregory Morse
 */
public class A240311 extends PartitionPredicateSequence {

  /** Construct the sequence. */
  public A240311() {
    super(0, true, p -> multiplicity(p, true) <= p[0]);
  }
}
