package irvine.oeis.a269;

import irvine.oeis.CachedSequence;
import irvine.oeis.EratosthenesFactorization;
import irvine.oeis.LudicSieve;

/**
 * A269355 Permutation of natural numbers: a(n) = A269380(A250469(n)).
 * @author Gregory Morse
 */
public class A269355 extends CachedSequence {

  /** Construct the sequence. */
  public A269355() {
    this(new EratosthenesFactorization(), new LudicSieve());
  }

  private A269355(final EratosthenesFactorization model, final LudicSieve ludic) {
    super(1, n -> ludic.shift(model.shift(n, 1), -1));
  }
}
