package irvine.oeis.a269;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.LuckySieve;

/**
 * A269372 Permutation of even numbers: a(n) = A269369(n+1) - 1.
 * @author Gregory Morse
 */
public class A269372 extends LambdaSequence {

  /** Construct the sequence. */
  public A269372() {
    this(new LuckySieve());
  }

  private A269372(final LuckySieve sieve) {
    super(0, n -> sieve.shift(Z.valueOf(n + 1), 1).subtract(1));
  }
}
