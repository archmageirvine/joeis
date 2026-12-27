package irvine.oeis.a304;

import irvine.oeis.a303.A303751;

/**
 * A304531 Suspected divisor-or-multiple permutation: a(1) = 1, and for n &gt; 1, a(n) is either the least unitary divisor of a(n-1) not already present, or (if all unitary divisors already used), a(n) = a(n-1) * {the least power of the least prime not dividing a(n-1) such that the term is not already present}.
 * @author Gregory Morse
 */
public class A304531 extends A303751 {

  /** Construct the sequence. */
  public A304531() {
    super(true);
  }
}
