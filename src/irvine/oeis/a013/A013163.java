package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013163 Expansion of e.g.f.: arctanh(arctanh(x)+log(x+1))=2*x-1/2!*x^2+20/3!*x^3-54/4!*x^4...
 * @author Sean A. Irvine
 */
public class A013163 extends EgfSequence {

  /** Construct the sequence. */
  public A013163() {
    super(0, "atanh((atanh(x)+log(1+x)))");
  }
}
