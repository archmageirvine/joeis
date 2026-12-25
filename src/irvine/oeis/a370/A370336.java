package irvine.oeis.a370;

import irvine.oeis.transform.RootSequence;

/**
 * A370336 Expansion of [ Sum_{n&gt;=0} 5^n * (2*4^n + 1)/3 * x^(n*(n+1)/2) ]^(1/3).
 * @author Gregory Morse
 */
public class A370336 extends RootSequence {

  /** Construct the sequence. */
  public A370336() {
    super(0, new A370335().skip(), 1, 3);
  }
}
