package irvine.oeis.a260;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.LuckySieve;

/**
 * A260438 Row index to A255545: If n is k-th Lucky number then a(n) = k, otherwise a(n) = number of the stage where n is removed in Lucky sieve.
 * n is removed in Lucky sieve.
 * @author Gregory Morse
 */
public class A260438 extends LambdaSequence {

  /** Construct the sequence. */
  public A260438() {
    this(new LuckySieve());
  }

  private A260438(final LuckySieve sieve) {
    super(1, n -> sieve.locate(Z.valueOf(n))[0]);
  }
}
