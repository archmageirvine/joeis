package irvine.oeis.a357;

import irvine.oeis.gf.ImplicitPartialThetaSequence;

/**
 * A357233 a(n) = coefficient of x^n in power series A(x) such that: 0 = Sum_{n&gt;=0} (-1)^n * x^(n*(n-1)/2) * A(x)^(n*(n+1)/2).
 * @author Gregory Morse
 */
public class A357233 extends ImplicitPartialThetaSequence {

  /** Construct the sequence. */
  public A357233() {
    super(Kind.PARTIAL_SIGNED);
  }
}
