package irvine.oeis.a250;

import irvine.oeis.CachedSequence;
import irvine.oeis.EratosthenesFactorization;

/**
 * A250472 Permutation of natural numbers: a(n) = A250470(2*n - 1).
 * @author Gregory Morse
 */
public class A250472 extends CachedSequence {

  /** Construct the sequence. */
  public A250472() {
    this(new EratosthenesFactorization());
  }

  private A250472(final EratosthenesFactorization model) {
    super(1, n -> model.shift(n.multiply2().subtract(1), -1));
  }
}
