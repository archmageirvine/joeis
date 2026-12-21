package irvine.oeis.a385;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a001.A001477;

/**
 * A385890 Positions of first appearances in A245563 = run lengths of binary indices.
 * @author Gregory Morse
 */
public class A385890 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A385890() {
    super(1, 1, new A001477(), n -> n.isZero() || (n.testBit(0) && n.or(n.shiftRight(1)).bitCount() == n.bitLength()));
  }
}
