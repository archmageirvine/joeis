package irvine.oeis.a255;

import irvine.oeis.LambdaSequence;
import irvine.oeis.LuckySieve;

/**
 * A255549 Main diagonal of Unlucky array: a(n) = A255543(n,n).
 * @author Gregory Morse
 */
public class A255549 extends LambdaSequence {

  /** Construct the sequence. */
  public A255549() {
    this(new LuckySieve());
  }

  private A255549(final LuckySieve sieve) {
    super(1, n -> sieve.removal(Math.toIntExact(n), n));
  }
}
