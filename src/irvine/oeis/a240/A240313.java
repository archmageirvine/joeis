package irvine.oeis.a240;

import irvine.oeis.PartitionPredicateSequence;

/**
 * A240313
 * @author Gregory Morse
 */
public class A240313 extends PartitionPredicateSequence {

  /** Construct the sequence. */
  public A240313() {
    super(0, true, p -> multiplicity(p, true) >= p[0]);
  }
}
