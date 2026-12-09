package irvine.oeis.a276;

import irvine.oeis.LambdaSequence;
import irvine.oeis.LudicSieve;

/**
 * A276576 Column 2 of A276580: a(n) = A276570(A254100(n)); the n-th postludic number modulo the corresponding Ludic number.
 * number.
 * @author Gregory Morse
 */
public class A276576 extends LambdaSequence {

  /** Construct the sequence. */
  public A276576() {
    this(new LudicSieve());
  }

  private A276576(final LudicSieve sieve) {
    super(1, n -> sieve.a(Math.toIntExact(n), 2).mod(sieve.pivot(Math.toIntExact(n))));
  }
}
