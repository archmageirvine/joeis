package irvine.oeis.a276;

import irvine.oeis.FilterPositionSequence;

/**
 * A276406 Positions of 1's in A276404.
 * @author Gregory Morse
 */
public class A276406 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A276406() {
    super(1, 1, new A276404(), 1);
  }
}
