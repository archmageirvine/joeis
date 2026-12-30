package irvine.oeis.a065;

import irvine.oeis.FilterSequence;

/**
 * A065280 The bisection of odd terms (the &lt;= 0 half of Z) of A065279.
 * @author Gregory Morse
 */
public class A065280 extends FilterSequence {

  /** Construct the sequence. */
  public A065280() {
    super(1, new A065279(), (n, k) -> (n & 1) != 0);
  }
}
