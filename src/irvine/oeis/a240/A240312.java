package irvine.oeis.a240;

import irvine.oeis.PartitionPredicateSequence;

/**
 * A240312
 * @author Gregory Morse
 */
public class A240312 extends PartitionPredicateSequence {

  /** Construct the sequence. */
  public A240312() {
    super(0, true, p -> multiplicity(p, true) == p[0]);
  }
}
