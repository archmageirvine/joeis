package irvine.oeis.a302;

import irvine.oeis.CachedSequence;
import irvine.oeis.EratosthenesFactorization;

/**
 * A302042 A032742 analog for a nonstandard factorization process based on the sieve of Eratosthenes (A083221).
 * @author Gregory Morse
 */
public class A302042 extends CachedSequence {

  /** Construct the sequence. */
  public A302042() {
    this(new EratosthenesFactorization());
  }

  private A302042(final EratosthenesFactorization model) {
    super(1, n -> model.discard(n, false));
  }
}
