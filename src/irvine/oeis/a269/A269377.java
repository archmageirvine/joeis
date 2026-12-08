package irvine.oeis.a269;

import irvine.oeis.LambdaSequence;
import irvine.oeis.LuckySieve;

/**
 * A269377 Tree of Lucky sieve: a(0) = 1, a(1) = 2; after which a(2n) = A269369(a(n)), a(2n+1) = 2*a(n).
 * @author Gregory Morse
 */
public class A269377 extends LambdaSequence {

  /** Construct the sequence. */
  public A269377() {
    this(new LuckySieve());
  }

  private A269377(final LuckySieve sieve) {
    super(0, n -> sieve.tree(n, false));
  }
}
