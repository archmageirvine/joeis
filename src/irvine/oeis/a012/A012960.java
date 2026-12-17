package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012960 Expansion of e.g.f. exp(arctan(x)+log(x+1)).
 * @author Sean A. Irvine
 */
public class A012960 extends EgfSequence {

  /** Construct the sequence. */
  public A012960() {
    super(0, "exp((atan(x)+log(1+x)))");
  }
}
