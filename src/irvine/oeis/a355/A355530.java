package irvine.oeis.a355;

import irvine.oeis.FilterPositionSequence;

/**
 * A355530 Squarefree numbers that are either even or have at least one pair of consecutive prime factors. Numbers n such that the minimal difference between adjacent 0-prepended prime indices of n is 1.
 * @author Gregory Morse
 */
public class A355530 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A355530() {
    super(1, 2, new A355528(), 1L);
  }
}
