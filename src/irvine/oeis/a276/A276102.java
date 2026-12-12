package irvine.oeis.a276;

import irvine.oeis.recur.FractionalFactorialRatioSequence;

/**
 * A276102 a(n) = (6*n)!*(n/5)!/((3*n)!*(2*n)!*(6*n/5)!).
 * @author Gregory Morse
 */
public class A276102 extends FractionalFactorialRatioSequence {

  /** Construct the sequence. */
  public A276102() {
    super(5, new long[] {30, 1}, new long[] {15, 10, 6});
  }
}
