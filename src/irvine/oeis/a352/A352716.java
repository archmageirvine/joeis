package irvine.oeis.a352;

import irvine.oeis.recur.GreedyAdjacentSequence;

/**
 * A352716 a(1)=1; thereafter a(n) = smallest positive integer not among the earlier terms of the sequence such that a(n) and a(n-1) have an even number of common 1-bits in their binary representations.
 * @author Gregory Morse
 */
public class A352716 extends GreedyAdjacentSequence {

  /** Construct the sequence. */
  public A352716() {
    super(2);
  }

  @Override
  protected boolean accept(final int n, final int older, final int last, final int k) {
    return (Integer.bitCount(last & k) & 1) == 0;
  }
}
