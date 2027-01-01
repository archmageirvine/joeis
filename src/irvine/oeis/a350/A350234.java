package irvine.oeis.a350;

import irvine.oeis.FilterPositionSequence;

/**
 * A350234 Positions of 1's in A350228.
 * @author Gregory Morse
 */
public class A350234 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A350234() {
    super(1, 1, new A350228(), 1);
  }
}
