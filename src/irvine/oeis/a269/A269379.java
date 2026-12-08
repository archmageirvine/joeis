package irvine.oeis.a269;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.LudicSieve;

/**
 * A269379 a(1) = 1; for n &gt; 1, a(n) = A255127(A260738(n)+1, A260739(n)).
 * @author Gregory Morse
 */
public class A269379 extends LambdaSequence {

  /** Construct the sequence. */
  public A269379() {
    this(new LudicSieve());
  }

  private A269379(final LudicSieve sieve) {
    super(1, n -> sieve.shift(Z.valueOf(n), 1));
  }
}
