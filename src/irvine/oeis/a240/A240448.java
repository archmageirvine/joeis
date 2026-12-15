package irvine.oeis.a240;

import irvine.oeis.PartitionPredicateSequence;

/**
 * A240448
 * @author Gregory Morse
 */
public class A240448 extends PartitionPredicateSequence {

  /** Construct the sequence. */
  public A240448() {
    super(0, false, p -> balance(p) < 0);
  }
}
