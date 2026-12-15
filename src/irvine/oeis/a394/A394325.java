package irvine.oeis.a394;

import irvine.oeis.PartitionPredicateSequence;

/**
 * A394325
 * @author Gregory Morse
 */
public class A394325 extends PartitionPredicateSequence {

  /** Construct the sequence. */
  public A394325() {
    super(1, false, p -> multiplicity(p, false) >= 2L * p[0]);
  }
}
