package irvine.oeis.a318;

import irvine.oeis.gf.EgfSequence;

/**
 * A318599 E.g.f. A(x) satisfies: A(x) = sin(x) + cos(x)*A(x)^2 with A(0)=1.
 * @author Georg Fischer
 */
public class A318599 extends EgfSequence {

  /** Construct the sequence. */
  public A318599() {
    super(0, "(1+sqrt((1-((2*x^0)*sin((2*x))))))/((2*x^0)*cos(x))");
  }
}
