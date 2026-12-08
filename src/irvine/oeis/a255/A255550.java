package irvine.oeis.a255;

import irvine.oeis.LambdaSequence;
import irvine.oeis.LuckySieve;

/**
 * A255550 Main diagonal of array A255551.
 * @author Gregory Morse
 */
public class A255550 extends LambdaSequence {

  /** Construct the sequence. */
  public A255550() {
    this(new LuckySieve());
  }

  private A255550(final LuckySieve sieve) {
    super(1, n -> sieve.shiftedEntry(Math.toIntExact(n), n));
  }
}
