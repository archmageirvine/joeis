package irvine.oeis.a344;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A344345 Digitally balanced numbers in Gray code: numbers whose binary reflected Gray code has the same number of 0's as 1's.
 * @author Gregory Morse
 */
public class A344345 extends FilterSequence {

  /** Construct the sequence. */
  public A344345() {
    super(1, new A000027(), t -> 2 * t.xor(t.shiftRight(1)).bitCount() == t.bitLength());
  }
}
