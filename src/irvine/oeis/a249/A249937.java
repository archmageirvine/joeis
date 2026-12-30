package irvine.oeis.a249;

import irvine.oeis.a222.A222658;

/**
 * A249937 G.f. satisfies: A(x) = Sum_{n&gt;=0} x^n * Sum_{k=0..n} x^k * {[x^k] A(x)^(4*n)}.
 * @author Gregory Morse
 */
public class A249937 extends A222658 {

  /** Construct the sequence. */
  public A249937() {
    super(4);
  }
}
