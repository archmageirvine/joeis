package irvine.oeis.a276;

import irvine.oeis.recur.FractionalFactorialRatioSequence;

/**
 * A276100 a(n) = (15*n)!*(n/2)!/((15*n/2)!*(5*n)!*(3*n)!).
 * @author Gregory Morse
 */
public class A276100 extends FractionalFactorialRatioSequence {

  /** Construct the sequence. */
  public A276100() {
    super(2, new long[] {30, 1}, new long[] {15, 10, 6});
  }
}
