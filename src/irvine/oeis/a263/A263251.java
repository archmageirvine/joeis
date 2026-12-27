package irvine.oeis.a263;

import irvine.oeis.FilterSequence;

/**
 * A263251 Odd bisection of A263087; number of solutions to x - d(x) = (2n+1)^2, where d(x) is the number of divisors of x (A000005).
 * @author Gregory Morse
 */
public class A263251 extends FilterSequence {

  /** Construct the sequence. */
  public A263251() {
    super(0, new A263087(), (k, v) -> (k & 1) == 1);
  }
}
