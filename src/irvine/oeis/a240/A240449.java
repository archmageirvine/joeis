package irvine.oeis.a240;

import irvine.oeis.PartitionPredicateSequence;

/**
 * A240449
 * @author Gregory Morse
 */
public class A240449 extends PartitionPredicateSequence {

  /** Construct the sequence. */
  public A240449() {
    super(0, true, p -> balance(p) <= 0);
  }
}
