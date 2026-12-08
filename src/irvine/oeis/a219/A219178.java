package irvine.oeis.a219;

import irvine.oeis.LambdaSequence;
import irvine.oeis.LuckySieve;

/**
 * A219178 a(n) = first unlucky number removed at the n-th stage of Lucky sieve.
 * @author Gregory Morse
 */
public class A219178 extends LambdaSequence {

  /** Construct the sequence. */
  public A219178() {
    this(new LuckySieve());
  }

  private A219178(final LuckySieve sieve) {
    super(1, n -> sieve.removal(Math.toIntExact(n), 1));
  }
}
