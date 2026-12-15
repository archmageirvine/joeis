package irvine.oeis.a394;

import irvine.oeis.PartitionPredicateSequence;

/**
 * A394321
 * @author Gregory Morse
 */
public class A394321 extends PartitionPredicateSequence {

  /** Construct the sequence. */
  public A394321() {
    super(1, false, p -> multiplicity(p, true) <= 2L * p[0]);
  }
}
