package irvine.oeis.a279;

import irvine.oeis.EratosthenesFactorization;

/**
 * A279348 a(1) = 1, for n &gt; 1, if A079559(n) = 0, a(n) = 2*a(A256992(n)), otherwise a(n) = A250469(a(A256992(n))).
 * @author Gregory Morse
 */
public class A279348 extends A279336 {

  /** Construct the sequence. */
  public A279348() {
    this(new EratosthenesFactorization());
  }

  private A279348(final EratosthenesFactorization model) {
    super(true, k -> model.shift(k, 1));
  }
}
