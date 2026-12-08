package irvine.oeis.a269;

import irvine.oeis.LambdaSequence;
import irvine.oeis.LuckySieve;

/**
 * A269375 Tree of Lucky sieve, mirrored: a(0) = 1, a(1) = 2; after which a(2n) = 2*a(n), a(2n+1) = A269369(a(n)).
 * @author Gregory Morse
 */
public class A269375 extends LambdaSequence {

  /** Construct the sequence. */
  public A269375() {
    this(new LuckySieve());
  }

  private A269375(final LuckySieve sieve) {
    super(0, n -> sieve.tree(n, true));
  }
}
