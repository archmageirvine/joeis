package irvine.oeis.a365;

import irvine.oeis.gf.EgfSequence;

/**
 * A365917 Expansion of e.g.f. 1 / ( 1 - Sum_{k&gt;=0} x^(4*k+5) / (4*k+5)! ).
 * @author Georg Fischer
 */
public class A365917 extends EgfSequence {

  /** Construct the sequence. */
  public A365917() {
    super(0, "1/((1+x)-((sinh(x)+sin(x))/(2*x^0)))");
  }
}
