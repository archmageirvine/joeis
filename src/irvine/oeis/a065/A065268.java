package irvine.oeis.a065;

import irvine.oeis.FilterSequence;

/**
 * A065268 The bisection of odd terms (the &lt;= 0 half of Z) of A065267.
 * @author Gregory Morse
 */
public class A065268 extends FilterSequence {

  /** Construct the sequence. */
  public A065268() {
    super(1, new A065267(), (n, k) -> (n & 1) != 0);
  }
}
