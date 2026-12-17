package irvine.oeis.a365;

import irvine.oeis.gf.EgfSequence;

/**
 * A365980 Expansion of e.g.f. 1 / ( 1 - Sum_{k&gt;=0} x^(2*k+3) / (2*k+3) ).
 * @author Georg Fischer
 */
public class A365980 extends EgfSequence {

  /** Construct the sequence. */
  public A365980() {
    super(0, "1/((1+x)-atanh(x))");
  }
}
