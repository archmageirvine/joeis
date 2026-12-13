package irvine.oeis.a357;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a355.A355917;

/**
 * A357370 Positions of 0's in A355917.
 * @author Gregory Morse
 */
public class A357370 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A357370() {
    super(1, 1, new A355917(), 0L);
  }
}
