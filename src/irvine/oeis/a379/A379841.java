package irvine.oeis.a379;

import irvine.oeis.FilterPositionSequence;

/**
 * A379841 Numbers that are the sum + product of some set of positive integers &gt; 1. Positions of nonzeros in A379679.
 * @author Gregory Morse
 */
public class A379841 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A379841() {
    super(1, 1, new A379679(), k -> !k.isZero());
  }
}
