package irvine.oeis.a240;

import irvine.oeis.PartitionPredicateSequence;

/**
 * A240539 Number of partitions p of n such that the m(M(p)) is a part, where m = multiplicity, M = the minimum multiplicity of the parts of p.
 * @author Gregory Morse
 */
public class A240539 extends PartitionPredicateSequence {

  /** Construct the sequence. */
  public A240539() {
    super(0, false, p -> hasMultiplicity(p, multiplicity(p, false)));
  }
}
