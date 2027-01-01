package irvine.oeis.a098;

import irvine.oeis.FilterPositionSequence;

/**
 * A098868 Numbers n where A098018(n)=0.
 * @author Gregory Morse
 */
public class A098868 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A098868() {
    super(1, 1, new A098018(), ZERO);
  }
}
