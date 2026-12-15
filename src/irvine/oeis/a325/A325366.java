package irvine.oeis.a325;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A325366
 * @author Gregory Morse
 */
public class A325366 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A325366() {
    super(true, p -> distinct(augmented(p)));
  }
}
