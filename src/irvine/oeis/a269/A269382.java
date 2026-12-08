package irvine.oeis.a269;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.LudicSieve;

/**
 * A269382 Permutation of even numbers: a(n) = A269379(n+1) - 1.
 * @author Gregory Morse
 */
public class A269382 extends LambdaSequence {

  /** Construct the sequence. */
  public A269382() {
    this(new LudicSieve());
  }

  private A269382(final LudicSieve sieve) {
    super(0, n -> sieve.shift(Z.valueOf(n + 1), 1).subtract(1));
  }
}
