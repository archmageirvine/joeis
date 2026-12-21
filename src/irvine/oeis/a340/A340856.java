package irvine.oeis.a340;

import irvine.oeis.FilterSequence;

/**
 * A340856 Squarefree numbers whose greatest prime index (A061395) is divisible by their number of prime factors (A001222).
 * @author Gregory Morse
 */
public class A340856 extends FilterSequence {

  /** Construct the sequence. */
  public A340856() {
    super(1, new A340610(), SQUAREFREE);
  }
}
