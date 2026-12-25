package irvine.oeis.a380;

import irvine.oeis.triangle.RationalFunctionArray;

/**
 * A380747 Array read by ascending antidiagonals: A(n,k) = [x^n] (1 - x)/(1 - k*x)^2.
 * @author Gregory Morse
 */
public class A380747 extends RationalFunctionArray {
  /** Construct the sequence. */
  public A380747() {
    super(0, 0, 0, "(1-x)/(1-K*x)^2");
    mDir = 1;
  }
}
