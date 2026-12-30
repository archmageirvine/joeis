package irvine.oeis.a115;

import irvine.oeis.recur.GreedyAdjacentSequence;

/**
 * A115510 a(1)=1. a(n) is smallest positive integer not occurring earlier in the sequence such that a(n) and a(n-1) have at least one 1-bit in the same position when they are written in binary.
 * @author Gregory Morse
 */
public class A115510 extends GreedyAdjacentSequence {

  /** Construct the sequence. */
  public A115510() {
    super(3);
  }

  @Override
  protected boolean accept(final int n, final int older, final int last, final int k) {
    return (last & k) != 0;
  }
}
