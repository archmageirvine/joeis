package irvine.oeis.a380;

import irvine.oeis.FilterPositionSequence;

/**
 * A380423 Positions of ones in A380419.
 * @author Gregory Morse
 */
public class A380423 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A380423() {
    super(1, 1, new A380419(), 1);
  }
}
