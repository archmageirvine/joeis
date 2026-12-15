package irvine.oeis.a240;

import irvine.oeis.PartitionPredicateSequence;

/**
 * A240451
 * @author Gregory Morse
 */
public class A240451 extends PartitionPredicateSequence {

  /** Construct the sequence. */
  public A240451() {
    super(0, false, p -> balance(p) > 0);
  }
}
