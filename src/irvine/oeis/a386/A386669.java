package irvine.oeis.a386;

import irvine.oeis.a260.A260147;

/**
 * A386669 G.f. Sum_{n=-oo..+oo} x^n * (1 + x^n)^(n^3).
 * @author Gregory Morse
 */
public class A386669 extends A260147 {

  /** Construct the sequence. */
  public A386669() {
    super(k -> Math.multiplyExact(Math.multiplyExact(k, k), k), false, false);
  }
}
