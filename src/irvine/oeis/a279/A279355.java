package irvine.oeis.a279;

import irvine.oeis.EratosthenesFactorization;
import irvine.oeis.a241.A241909;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A279355 Permutation of natural numbers: a(n) = A249817(A241909(n)).
 * @author Gregory Morse
 */
public class A279355 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A279355() {
    this(new EratosthenesFactorization());
  }

  private A279355(final EratosthenesFactorization model) {
    super(new A241909(), n -> model.exchange(n, false));
  }
}
