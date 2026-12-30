package irvine.oeis.a065;

import irvine.oeis.FilterSequence;

/**
 * A065292 The bisection of odd terms (the &lt;= 0 half of Z) of A065291.
 * @author Gregory Morse
 */
public class A065292 extends FilterSequence {

  /** Construct the sequence. */
  public A065292() {
    super(1, new A065291(), (n, k) -> (n & 1) != 0);
  }
}
