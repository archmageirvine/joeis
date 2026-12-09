package irvine.oeis.a260;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.LuckySieve;

/**
 * A260439 Column index to A255551: a(1) = 0; for n &gt; 1: if n is Lucky number then a(n) = 1, otherwise for a(2k) = k, and for odd unlucky numbers, a(n) = 1 + the position at the stage where n is removed in the Lucky sieve.
 * = k, and for odd unlucky numbers, a(n) = 1 + the position at the stage where n is removed in the Lucky sieve.
 * @author Gregory Morse
 */
public class A260439 extends LambdaSequence {

  /** Construct the sequence. */
  public A260439() {
    this(new LuckySieve());
  }

  private A260439(final LuckySieve sieve) {
    super(1, n -> sieve.shiftedPosition(Z.valueOf(n))[1]);
  }
}
