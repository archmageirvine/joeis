package irvine.oeis.a335;

import irvine.oeis.FilterNumberSequence;

/**
 * A335042 Numbers whose binary representation encodes a (binary) max-heap on elements from the set {0,1} with root at the most significant bit and a min-heap with root at the least significant bit.
 * @author Gregory Morse
 */
public class A335042 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A335042() {
    super(1, 0, k -> A335039.isHeap(k, false, false) && A335039.isHeap(k, true, true));
  }
}
