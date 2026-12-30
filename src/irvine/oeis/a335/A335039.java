package irvine.oeis.a335;

import irvine.oeis.FilterNumberSequence;

/**
 * A335039 Numbers whose binary representation encodes a (binary) max-heap on elements from the set {0,1} with root at the least significant bit.
 * @author Gregory Morse
 */
public class A335039 extends FilterNumberSequence {

  static boolean isHeap(final long n, final boolean reverse, final boolean max) {
    final int last = Long.SIZE - Long.numberOfLeadingZeros(n) - 1;
    for (int k = 1; k <= last; ++k) {
      final int parent = (k - 1) / 2;
      final long childBit = (n >>> (reverse ? last - k : k)) & 1;
      final long parentBit = (n >>> (reverse ? last - parent : parent)) & 1;
      if (max ? childBit > parentBit : childBit < parentBit) {
        return false;
      }
    }
    return true;
  }

  /** Construct the sequence. */
  public A335039() {
    super(1, 0, k -> isHeap(k, false, true));
  }
}
