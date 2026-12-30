package irvine.oeis.a249;

import irvine.oeis.a222.A222658;

/**
 * A249936 G.f. satisfies: A(x) = Sum_{n&gt;=0} x^n * Sum_{k=0..n} x^k * {[x^k] A(x)^(3*n)}.
 * @author Gregory Morse
 */
public class A249936 extends A222658 {

  /** Construct the sequence. */
  public A249936() {
    super(3);
  }
}
