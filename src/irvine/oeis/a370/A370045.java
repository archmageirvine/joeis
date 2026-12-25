package irvine.oeis.a370;

import irvine.oeis.transform.RootSequence;

/**
 * A370045 Expansion of 1 / Sum_{n&gt;=0} (-4)^n * (2*4^n + 1)/3 * x^(n*(n+1)/2).
 * @author Gregory Morse
 */
public class A370045 extends RootSequence {

  /** Construct the sequence. */
  public A370045() {
    super(0, new A370018().skip(), -1, 1);
  }
}
