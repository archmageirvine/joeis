package irvine.oeis.a256;

import irvine.oeis.LambdaSequence;
import irvine.oeis.LudicSieve;

/**
 * A256482 a(n) = A254100(n) - A003309(n+1).
 * @author Gregory Morse
 */
public class A256482 extends LambdaSequence {

  /** Construct the sequence. */
  public A256482() {
    this(new LudicSieve());
  }

  private A256482(final LudicSieve sieve) {
    super(1, n -> {
      final int row = Math.toIntExact(n);
      return sieve.a(row, 2).subtract(sieve.pivot(row));
    });
  }
}
