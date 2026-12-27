package irvine.oeis.a263;

import irvine.oeis.FilterSequence;

/**
 * A263250 Even bisection of A263087; number of solutions to x - d(x) = 4(n^2), where d(x) is the number of divisors of x (A000005).
 * @author Gregory Morse
 */
public class A263250 extends FilterSequence {

  /** Construct the sequence. */
  public A263250() {
    super(0, new A263087(), (k, v) -> (k & 1) == 0);
  }
}
