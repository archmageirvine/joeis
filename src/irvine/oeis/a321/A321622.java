package irvine.oeis.a321;

import irvine.oeis.StretchedRiordanTriangle;

/**
 * A321622 The Riordan square of the Fine numbers, triangle read by rows, T(n, k) for 0 &lt;= k&lt;= n.
 * @author Gregory Morse
 */
public class A321622 extends StretchedRiordanTriangle {

  /** Construct the sequence. */
  public A321622() {
    super("1+x*((2/(1+sqrt(1-4*(x))))/(1+x*(2/(1+sqrt(1-4*(x))))))", "((1+x*((2/(1+sqrt(1-4*(x))))/(1+x*(2/(1+sqrt(1-4*(x)))))))-1)/x");
  }
}
