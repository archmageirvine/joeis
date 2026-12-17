package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012934 Expansion of e.g.f.: sec(tan(x)+log(x+1))=1+4/2!*x^2-6/3!*x^3+115/4!*x^4-500/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012934 extends EgfSequence {

  /** Construct the sequence. */
  public A012934() {
    super(0, "sec((tan(x)+log(1+x)))");
  }
}
