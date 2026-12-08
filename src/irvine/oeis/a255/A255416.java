package irvine.oeis.a255;

import irvine.oeis.LambdaSequence;
import irvine.oeis.LudicSieve;

/**
 * A255416 Row 6 of Ludic array A255127.
 * @author Gregory Morse
 */
public class A255416 extends LambdaSequence {

  /** Construct the sequence. */
  public A255416() {
    this(new LudicSieve());
  }

  private A255416(final LudicSieve sieve) {
    super(1, n -> sieve.a(6, n));
  }
}
