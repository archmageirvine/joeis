package irvine.oeis.a196;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000045;

/**
 * A196024 Odious Fibonacci numbers.
 * @author Gregory Morse
 */
public class A196024 extends FilterSequence {

  /** Construct the sequence. */
  public A196024() {
    super(1, new A000045().skip(2), n -> (n.bitCount() & 1) != 0);
  }
}
