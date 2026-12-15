package irvine.oeis.a260;

import irvine.oeis.FilterPositionSequence;

/**
 * A260480
 * @author Gregory Morse
 */
public class A260480 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A260480() {
    super(1, 1, new A260455(), 1);
  }
}
