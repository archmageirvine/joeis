package irvine.oeis.a398;

import irvine.oeis.LambdaSequence;

/**
 * A398431 a(n) is the least positive multiple of n that is a factorial base Niven number.
 * @author Gregory Morse
 */
public class A398431 extends LambdaSequence {

  /** Construct the sequence. */
  public A398431() {
    super(1, n -> MULTIPLIER.a(n).multiply(n));
  }
  private static final A398496 MULTIPLIER = new A398496();
}
