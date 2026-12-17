package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012314 Expansion of e.g.f. sec(arcsin(x)*log(x+1)).
 * @author Sean A. Irvine
 */
public class A012314 extends EgfSequence {

  /** Construct the sequence. */
  public A012314() {
    super(0, "sec((asin(x)*log(1+x)))");
  }
}
