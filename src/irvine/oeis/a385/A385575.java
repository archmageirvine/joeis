package irvine.oeis.a385;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A385575 Numbers whose binary indices have the same number of adjacent parts differing by 1 as adjacent parts differing by more than 1.
 * @author Gregory Morse
 */
public class A385575 extends FilterSequence {

  /** Construct the sequence. */
  public A385575() {
    super(1, new A000027(), n -> 2 * n.and(n.shiftRight(1)).bitCount() == n.bitCount() - 1);
  }
}
