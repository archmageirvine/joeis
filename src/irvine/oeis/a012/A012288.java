package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012288 Expansion of e.g.f. sec(sin(x)*log(x+1)).
 * @author Sean A. Irvine
 */
public class A012288 extends EgfSequence {

  /** Construct the sequence. */
  public A012288() {
    super(0, "sec((sin(x)*log(1+x)))");
  }
}
