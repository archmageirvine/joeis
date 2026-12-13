package irvine.oeis.a387;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a386.A386482;

/**
 * A387558 Numbers k such that A386482(k) is even.
 * @author Gregory Morse
 */
public class A387558 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A387558() {
    super(1, 1, new A386482(), EVEN);
  }
}
