package irvine.oeis.a252;

import irvine.oeis.FixedPointPositionSequence;

/**
 * A252078 Fixed points of permutations A252001 and A252002.
 * @author Gregory Morse
 */
public class A252078 extends FixedPointPositionSequence {

  /** Construct the sequence. */
  public A252078() {
    super(1, new A252001());
  }
}
