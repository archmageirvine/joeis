package irvine.oeis.a260;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.LudicSieve;

/**
 * A260738 Row index to A255127: a(1) = 0; for n &gt; 1, a(n) = number of the stage where n is removed in the sieve which produces Ludic numbers.
 * which produces Ludic numbers.
 * @author Gregory Morse
 */
public class A260738 extends LambdaSequence {

  /** Construct the sequence. */
  public A260738() {
    this(new LudicSieve());
  }

  private A260738(final LudicSieve sieve) {
    super(1, n -> sieve.position(Z.valueOf(n))[0]);
  }
}
