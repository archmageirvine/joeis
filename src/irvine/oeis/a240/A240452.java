package irvine.oeis.a240;

import irvine.oeis.PartitionPredicateSequence;

/**
 * A240452
 * @author Gregory Morse
 */
public class A240452 extends PartitionPredicateSequence {

  /** Construct the sequence. */
  public A240452() {
    super(0, true, p -> balance(p) >= 0);
  }
}
