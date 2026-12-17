package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012895 Expansion of e.g.f.: arctanh(sin(x)+log(x+1))=2*x-1/2!*x^2+17/3!*x^3-54/4!*x^4+933/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012895 extends EgfSequence {

  /** Construct the sequence. */
  public A012895() {
    super(0, "atanh((sin(x)+log(1+x)))");
  }
}
