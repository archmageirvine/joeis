package irvine.oeis.a268;

import irvine.oeis.a260.A260147;

/**
 * A268298 G.f.: Sum_{n=-oo..+oo} x^n * (1 - x^n)^(3*n).
 * @author Gregory Morse
 */
public class A268298 extends A260147 {

  /** Construct the sequence. */
  public A268298() {
    super(k -> 3 * k, true, false);
  }
}
