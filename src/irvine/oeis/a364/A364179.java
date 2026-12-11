package irvine.oeis.a364;

import irvine.oeis.recur.FractionalFactorialRatioSequence;

/**
 * A364179 a(n) = (10*n)!*(n/2)!/((5*n)!*(4*n)!*(3*n/2)!).
 * @author Gregory Morse
 */
public class A364179 extends FractionalFactorialRatioSequence {

  /** Construct the sequence. */
  public A364179() {
    super(2, new long[] {20, 1}, new long[] {10, 8, 3});
  }
}
