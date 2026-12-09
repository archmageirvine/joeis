package irvine.oeis.a260;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.LuckySieve;

/**
 * A260437 Column index to A255543: if n is Lucky number then a(n) = 0, otherwise a(n) = the position at the stage where n is removed in the Lucky sieve.
 * where n is removed in the Lucky sieve.
 * @author Gregory Morse
 */
public class A260437 extends LambdaSequence {

  /** Construct the sequence. */
  public A260437() {
    this(new LuckySieve());
  }

  private A260437(final LuckySieve sieve) {
    super(1, n -> sieve.locate(Z.valueOf(n))[1]);
  }
}
