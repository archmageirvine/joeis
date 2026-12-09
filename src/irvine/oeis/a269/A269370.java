package irvine.oeis.a269;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.LuckySieve;

/**
 * A269370 a(1) = 1, after which, for odd n: a(n) = A260439(n)-th number k for which A260438(k) = A260438(n)-1, and for even n: a(n) = a(n/2).
 * for even n: a(n) = a(n/2).
 * @author Gregory Morse
 */
public class A269370 extends LambdaSequence {

  /** Construct the sequence. */
  public A269370() {
    this(new LuckySieve());
  }

  private A269370(final LuckySieve sieve) {
    super(1, n -> sieve.shift(Z.valueOf(n >>> Long.numberOfTrailingZeros(n)), -1));
  }
}
