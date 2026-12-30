package irvine.oeis.a138;

import irvine.math.function.Functions;

/**
 * A138310 a(1)=1. a(n) = smallest positive integer not occurring among the first n-1 terms of the sequence that is coprime to n and is coprime to every (nonzero) exponent in the prime factorization of n.
 * @author Gregory Morse
 */
public class A138310 extends A138311 {

  /** Construct the sequence. */
  public A138310() {
    super(3);
  }

  @Override
  protected boolean accept(final int n, final int older, final int last, final int k) {
    return Functions.GCD.i(n, k) == 1 && super.accept(n, older, last, k);
  }
}
