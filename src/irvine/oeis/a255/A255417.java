package irvine.oeis.a255;

import irvine.oeis.LambdaSequence;
import irvine.oeis.LudicSieve;

/**
 * A255417 Row 7 of Ludic array A255127.
 * @author Gregory Morse
 */
public class A255417 extends LambdaSequence {

  /** Construct the sequence. */
  public A255417() {
    this(new LudicSieve());
  }

  private A255417(final LudicSieve sieve) {
    super(1, n -> sieve.a(7, n));
  }
}
