package irvine.oeis.a380;

import irvine.oeis.FilterPositionSequence;

/**
 * A380422 Positions of ones in A380418.
 * @author Gregory Morse
 */
public class A380422 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A380422() {
    super(1, 1, new A380418(), 1);
  }
}
