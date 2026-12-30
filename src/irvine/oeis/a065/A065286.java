package irvine.oeis.a065;

import irvine.oeis.FilterSequence;

/**
 * A065286 The bisection of odd terms (the &lt;= 0 half of Z) of A065285.
 * @author Gregory Morse
 */
public class A065286 extends FilterSequence {

  /** Construct the sequence. */
  public A065286() {
    super(1, new A065285(), (n, k) -> (n & 1) != 0);
  }
}
