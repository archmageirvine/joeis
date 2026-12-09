package irvine.oeis.a269;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.LuckySieve;

/**
 * A269369 a(1) = 1, a(n) = A260439(n)-th number k for which A260438(k) = A260438(n)+1; a(n) = A255551(A260438(n)+1, A260439(n)).
 * A260439(n)).
 * @author Gregory Morse
 */
public class A269369 extends LambdaSequence {

  /** Construct the sequence. */
  public A269369() {
    this(new LuckySieve());
  }

  private A269369(final LuckySieve sieve) {
    super(1, n -> sieve.shift(Z.valueOf(n), 1));
  }
}
