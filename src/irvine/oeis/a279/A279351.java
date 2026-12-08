package irvine.oeis.a279;

import irvine.oeis.EratosthenesFactorization;
import irvine.oeis.a122.A122111;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A279351 Permutation of natural numbers: a(n) = A249817(A122111(n)).
 * @author Gregory Morse
 */
public class A279351 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A279351() {
    this(new EratosthenesFactorization());
  }

  private A279351(final EratosthenesFactorization model) {
    super(new A122111(), n -> model.exchange(n, false));
  }
}
