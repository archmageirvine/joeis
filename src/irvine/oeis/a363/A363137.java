package irvine.oeis.a363;

import irvine.oeis.a361.A361770;

/**
 * A363137 Expansion of g.f. A(x) satisfying A(x)^4 = Sum_{n=-oo..+oo} (-x)^n * (A(x)^5 + x^(n-1))^(n+1).
 * @author Gregory Morse
 */
public class A363137 extends A361770 {

  /** Construct the sequence. */
  public A363137() {
    super(4);
  }
}
