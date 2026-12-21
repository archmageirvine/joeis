package irvine.oeis.a335;

import irvine.oeis.FilterPositionSequence;

/**
 * A335463 Numbers k such that there exists a permutation of the prime indices of k matching both (1,2,1) and (2,1,2).
 * @author Gregory Morse
 */
public class A335463 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A335463() {
    super(1, 1, new A335462(), t -> !t.isZero());
  }
}
