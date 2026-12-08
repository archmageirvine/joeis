package irvine.oeis.a255;

import irvine.oeis.LuckySieve;
import irvine.oeis.a252.A252460;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A255553 Permutation of natural numbers: a(n) = A255551(A252460(n)).
 * @author Gregory Morse
 */
public class A255553 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A255553() {
    this(new LuckySieve());
  }

  private A255553(final LuckySieve sieve) {
    super(new A252460(), sieve::permutation);
  }
}
