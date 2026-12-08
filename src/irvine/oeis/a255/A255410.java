package irvine.oeis.a255;

import irvine.oeis.LambdaSequence;
import irvine.oeis.LudicSieve;

/**
 * A255410 Main diagonal of Ludic array A255127 (and A255129): a(n) = A255127(n,n).
 * @author Gregory Morse
 */
public class A255410 extends LambdaSequence {

  /** Construct the sequence. */
  public A255410() {
    this(new LudicSieve());
  }

  private A255410(final LudicSieve sieve) {
    super(1, n -> sieve.a(Math.toIntExact(n), n));
  }
}
