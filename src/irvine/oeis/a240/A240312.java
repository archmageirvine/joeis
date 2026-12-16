package irvine.oeis.a240;

import irvine.oeis.PartitionPredicateSequence;

/**
 * A240312 Number of partitions p of n such that (maximal multiplicity of the parts of p) = (maximal part of p).
 * @author Gregory Morse
 */
public class A240312 extends PartitionPredicateSequence {

  /** Construct the sequence. */
  public A240312() {
    super(0, true, p -> multiplicity(p, true) == p[0]);
  }
}
