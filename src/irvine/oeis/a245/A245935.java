package irvine.oeis.a245;

import irvine.oeis.DifferenceSequence;

/**
 * A245935 First differences of A245934; see Comments.
 * @author Gregory Morse
 */
public class A245935 extends DifferenceSequence {
  /** Construct the sequence. */
  public A245935() {
    super(1, new A245934());
  }
}
