package irvine.oeis.a365;

import irvine.oeis.gf.EgfSequence;

/**
 * A365911 Expansion of e.g.f. 1 / ( 1 - Sum_{k&gt;=0} x^(4*k+3) / (4*k+3)! ).
 * @author Georg Fischer
 */
public class A365911 extends EgfSequence {

  /** Construct the sequence. */
  public A365911() {
    super(0, "1/(1-((sinh(x)-sin(x))/(2*x^0)))");
  }
}
