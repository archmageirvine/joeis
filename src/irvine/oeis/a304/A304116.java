package irvine.oeis.a304;

import irvine.oeis.FilterPositionSequence;

/**
 * A304116 Numbers k such that A304036(k) = 2.
 * @author Gregory Morse
 */
public class A304116 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A304116() {
    super(1, 0, new A304036(), 2);
  }
}
