package irvine.oeis.a366;

import irvine.oeis.a358.A358937;

/**
 * A366229 Expansion of g.f. A(x) satisfying 1 = Sum_{n=-oo..+oo} x^n * (x^(3*n+1) - A(x))^n.
 * @author Gregory Morse
 */
public class A366229 extends A358937 {

  /** Construct the sequence. */
  public A366229() {
    super(3);
  }
}
