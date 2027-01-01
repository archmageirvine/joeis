package irvine.oeis.a178;

import irvine.oeis.a212.A212370;

/**
 * A178324 G.f.: A(x) = Sum_{n&gt;=0} x^n/[Sum_{k=0..n} C(n,k)^2*(-x)^k].
 * @author Gregory Morse
 */
public class A178324 extends A212370 {

  /** Construct the sequence. */
  public A178324() {
    super(-1);
  }
}
