package irvine.oeis.a267;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000045;

/**
 * A267424 Fibonacci numbers that are not of the form x^2 + y^2 + z^2 where x, y and z are integers.
 * @author Gregory Morse
 */
public class A267424 extends FilterSequence {

  /** Construct the sequence. */
  public A267424() {
    super(1, new A000045(), n -> !n.isZero() && n.shiftRight(n.getLowestSetBit() & ~1).mod(8) == 7);
  }
}
