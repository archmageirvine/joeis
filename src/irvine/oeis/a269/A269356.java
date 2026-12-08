package irvine.oeis.a269;

import irvine.oeis.CachedSequence;
import irvine.oeis.EratosthenesFactorization;
import irvine.oeis.LudicSieve;

/**
 * A269356 Permutation of natural numbers: a(n) = A268674(A269379(n)).
 * @author Gregory Morse
 */
public class A269356 extends CachedSequence {

  /** Construct the sequence. */
  public A269356() {
    this(new EratosthenesFactorization(), new LudicSieve());
  }

  private A269356(final EratosthenesFactorization model, final LudicSieve ludic) {
    super(1, n -> model.shift(ludic.shift(n, 1), -1));
  }
}
