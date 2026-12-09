package irvine.oeis.a257;

import irvine.oeis.LambdaSequence;
import irvine.oeis.LuckySieve;

/**
 * A257256 Difference between {the first unlucky number removed at the n-th stage of Lucky sieve} and {the n-th Lucky number}: a(n) = A219178(n) - A000959(n).
 * Lucky number}: a(n) = A219178(n) - A000959(n).
 * @author Gregory Morse
 */
public class A257256 extends LambdaSequence {

  /** Construct the sequence. */
  public A257256() {
    this(new LuckySieve());
  }

  private A257256(final LuckySieve sieve) {
    super(1, n -> sieve.removal(Math.toIntExact(n), 1).subtract(sieve.lucky(n)));
  }
}
