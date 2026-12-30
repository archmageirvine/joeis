package irvine.oeis.a356;

import irvine.oeis.a354.A354248;

/**
 * A356503 G.f. A(x) satisfies: 3 = Sum_{n=-oo..+oo} (-x)^(n^2) * A(x)^((n-1)^2).
 * @author Gregory Morse
 */
public class A356503 extends A354248 {

  /** Construct the sequence. */
  public A356503() {
    super(3);
  }
}
