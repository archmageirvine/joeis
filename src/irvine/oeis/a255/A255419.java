package irvine.oeis.a255;

import irvine.oeis.LambdaSequence;
import irvine.oeis.LudicSieve;

/**
 * A255419 Row 9 of Ludic array A255127.
 * @author Gregory Morse
 */
public class A255419 extends LambdaSequence {

  /** Construct the sequence. */
  public A255419() {
    this(new LudicSieve());
  }

  private A255419(final LudicSieve sieve) {
    super(1, n -> sieve.a(9, n));
  }
}
