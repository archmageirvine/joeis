package irvine.oeis.a287;

import irvine.oeis.FilterPositionSequence;

/**
 * A287107 Positions of 2 in A287104.
 * @author Gregory Morse
 */
public class A287107 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A287107() {
    super(1, 1, new A287104(), 2L);
  }
}
