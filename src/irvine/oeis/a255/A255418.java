package irvine.oeis.a255;

import irvine.oeis.LambdaSequence;
import irvine.oeis.LudicSieve;

/**
 * A255418 Row 8 of Ludic array A255127.
 * @author Gregory Morse
 */
public class A255418 extends LambdaSequence {

  /** Construct the sequence. */
  public A255418() {
    this(new LudicSieve());
  }

  private A255418(final LudicSieve sieve) {
    super(1, n -> sieve.a(8, n));
  }
}
