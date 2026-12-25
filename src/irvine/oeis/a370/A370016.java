package irvine.oeis.a370;

import irvine.oeis.transform.RootSequence;

/**
 * A370016 Expansion of A(x) = [ Sum_{n&gt;=0} 2^(n*(n-1)/2) * (1 + 2^(2*n+1))/3 * x^(n*(n+1)/2) ]^(1/3).
 * @author Gregory Morse
 */
public class A370016 extends RootSequence {

  /** Construct the sequence. */
  public A370016() {
    super(0, new A370015().skip(), 1, 3);
  }
}
