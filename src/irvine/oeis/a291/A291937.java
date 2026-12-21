package irvine.oeis.a291;

import irvine.oeis.a260.A260147;

/**
 * A291937 G.f.: Sum_{n=-oo..+oo} n * x^n * (1 - x^n)^n.
 * @author Gregory Morse
 */
public class A291937 extends A260147 {

  /** Construct the sequence. */
  public A291937() {
    super(k -> k, true, true);
  }
}
