package irvine.oeis.a380;

import irvine.oeis.FilterPositionSequence;

/**
 * A380420 Positions of ones in A380417.
 * @author Gregory Morse
 */
public class A380420 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A380420() {
    super(1, 1, new A380417(), 1);
  }
}
