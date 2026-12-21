package irvine.oeis.a355;

import irvine.oeis.FilterPositionSequence;

/**
 * A355527 Squarefree numbers having at least one pair of consecutive prime factors. Numbers n such that the minimal difference between adjacent prime indices of n is 1.
 * @author Gregory Morse
 */
public class A355527 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A355527() {
    super(1, 2, new A355524(), 1L);
  }
}
