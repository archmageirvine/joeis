package irvine.oeis.a065;

import irvine.oeis.FilterSequence;

/**
 * A065274 The bisection of odd terms (the &lt;= 0 half of Z) of A065273.
 * @author Gregory Morse
 */
public class A065274 extends FilterSequence {

  /** Construct the sequence. */
  public A065274() {
    super(0, new A065273(), (n, k) -> (n & 1) != 0);
  }
}
