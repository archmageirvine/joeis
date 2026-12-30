package irvine.oeis.a352;

import irvine.oeis.recur.GreedyAdjacentSequence;

/**
 * A352715 a(1)=1; thereafter a(n) = smallest positive integer not among the earlier terms of the sequence such that a(n) and a(n-1) have floor(k/2) common 1-bits in their binary representations, where k is the number of bits in the binary representation of a(n-1).
 * @author Gregory Morse
 */
public class A352715 extends GreedyAdjacentSequence {

  /** Construct the sequence. */
  public A352715() {
    super(2);
  }

  @Override
  protected boolean accept(final int n, final int older, final int last, final int k) {
    return Integer.bitCount(last & k) == (Integer.SIZE - Integer.numberOfLeadingZeros(last)) / 2;
  }
}
