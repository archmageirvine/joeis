package irvine.oeis.a224;

import irvine.oeis.FilterPositionSequence;

/**
 * A224771 Numbers that are the sum of 3 distinct and primitive nonzero squares.
 * @author Gregory Morse
 */
public class A224771 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A224771() {
    super(1, 1, new A224772(), k -> k.signum() > 0);
  }
}
