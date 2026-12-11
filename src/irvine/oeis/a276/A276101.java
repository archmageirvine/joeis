package irvine.oeis.a276;

import irvine.oeis.recur.FractionalFactorialRatioSequence;

/**
 * A276101 a(n) = (10*n)!*(n/3)!/((5*n)!*(10*n/3)!*(2*n)!).
 * @author Gregory Morse
 */
public class A276101 extends FractionalFactorialRatioSequence {

  /** Construct the sequence. */
  public A276101() {
    super(3, new long[] {30, 1}, new long[] {15, 10, 6});
  }
}
