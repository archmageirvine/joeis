package irvine.oeis.a355;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a354.A354606;

/**
 * A355606 The indices where A354606(n) = 1.
 * @author Gregory Morse
 */
public class A355606 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A355606() {
    super(1, 1, new A354606(), 1);
  }
}
