package irvine.oeis.a370;

import irvine.oeis.transform.RootSequence;

/**
 * A370044 Expansion of [ Sum_{n&gt;=0} (-4)^n * (2*4^n + 1)/3 * x^(n*(n+1)/2) ]^(-1/3).
 * @author Gregory Morse
 */
public class A370044 extends RootSequence {

  /** Construct the sequence. */
  public A370044() {
    super(0, new A370018().skip(), -1, 3);
  }
}
