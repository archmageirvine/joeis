package irvine.oeis.a240;

import irvine.oeis.PartitionPredicateSequence;

/**
 * A240539
 * @author Gregory Morse
 */
public class A240539 extends PartitionPredicateSequence {

  /** Construct the sequence. */
  public A240539() {
    super(0, false, p -> hasMultiplicity(p, multiplicity(p, false)));
  }
}
