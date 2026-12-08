package irvine.oeis.a254;

import irvine.oeis.LambdaSequence;
import irvine.oeis.LudicSieve;

/**
 * A254100 Postludic numbers: Second column of Ludic array A255127.
 * @author Gregory Morse
 */
public class A254100 extends LambdaSequence {

  /** Construct the sequence. */
  public A254100() {
    this(new LudicSieve());
  }

  private A254100(final LudicSieve sieve) {
    super(1, n -> sieve.a(Math.toIntExact(n), 2));
  }
}
