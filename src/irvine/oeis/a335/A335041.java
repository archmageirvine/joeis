package irvine.oeis.a335;

import irvine.oeis.FilterNumberSequence;

/**
 * A335041 Numbers whose binary representation encodes a (binary) min-heap on elements from the set {0,1} with root at the least significant bit.
 * @author Gregory Morse
 */
public class A335041 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A335041() {
    super(1, 0, k -> A335039.isHeap(k, false, false));
  }
}
