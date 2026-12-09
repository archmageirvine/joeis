package irvine.oeis.a260;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.LudicSieve;

/**
 * A260739 Column index to A255127: a(1) = 1; for n &gt; 1, a(n) = the position at the stage where n is removed in the sieve which produces Ludic numbers.
 * the sieve which produces Ludic numbers.
 * @author Gregory Morse
 */
public class A260739 extends LambdaSequence {

  /** Construct the sequence. */
  public A260739() {
    this(new LudicSieve());
  }

  private A260739(final LudicSieve sieve) {
    super(1, n -> sieve.position(Z.valueOf(n))[1]);
  }
}
