package irvine.oeis.a265;

import irvine.oeis.a173.A173217;

/**
 * A265937 G.f.: Sum_{n&gt;=0} (1 + x)^(n*(n+1)/2) / 2^n.
 * @author Gregory Morse
 */
public class A265937 extends A173217 {

  /** Construct the sequence. */
  public A265937() {
    super(j -> j * (j + 1) / 2, 2);
  }
}
