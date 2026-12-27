package irvine.oeis.a265;

import irvine.oeis.a173.A173217;

/**
 * A265936 G.f.: Sum_{n&gt;=0} (1 + x)^(n^2) / 2^n.
 * @author Gregory Morse
 */
public class A265936 extends A173217 {

  /** Construct the sequence. */
  public A265936() {
    super(j -> j * j, 2);
  }
}
