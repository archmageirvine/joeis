package irvine.oeis.a260;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.LuckySieve;

/**
 * A260429 Column index to A255545: if n is Lucky number, then a(n) = 1, otherwise a(n) = 1 + the position at the stage where n is removed in the Lucky sieve.
 * stage where n is removed in the Lucky sieve.
 * @author Gregory Morse
 */
public class A260429 extends LambdaSequence {

  /** Construct the sequence. */
  public A260429() {
    this(new LuckySieve());
  }

  private A260429(final LuckySieve sieve) {
    super(1, n -> sieve.locate(Z.valueOf(n))[1].add(1));
  }
}
