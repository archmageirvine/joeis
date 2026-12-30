package irvine.oeis.a335;

import irvine.oeis.FilterNumberSequence;

/**
 * A335040 Numbers whose binary representation encodes a (binary) max-heap on elements from the set {0,1} with root at the most significant bit.
 * @author Gregory Morse
 */
public class A335040 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A335040() {
    super(1, 0, k -> A335039.isHeap(k, true, true));
  }
}
