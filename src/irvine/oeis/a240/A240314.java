package irvine.oeis.a240;

import irvine.oeis.PartitionPredicateSequence;

/**
 * A240314
 * @author Gregory Morse
 */
public class A240314 extends PartitionPredicateSequence {

  /** Construct the sequence. */
  public A240314() {
    super(0, false, p -> multiplicity(p, true) > p[0]);
  }
}
