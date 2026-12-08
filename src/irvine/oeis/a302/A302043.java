package irvine.oeis.a302;

import irvine.oeis.CachedSequence;

/**
 * A302043 a(n) = n - A302042(n); an analog of A060681 based on the sieve of Eratosthenes (A083221).
 * @author Gregory Morse
 */
public class A302043 extends CachedSequence {

  /** Construct the sequence. */
  public A302043() {
    this(new A302042());
  }

  private A302043(final A302042 discard) {
    super(1, n -> n.subtract(discard.a(n)));
  }
}
