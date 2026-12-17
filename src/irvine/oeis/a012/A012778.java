package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012778 Expansion of e.g.f. sec(sec(x)*log(x+1)).
 * @author Sean A. Irvine
 */
public class A012778 extends EgfSequence {

  /** Construct the sequence. */
  public A012778() {
    super(0, "sec((sec(x)*log(1+x)))");
  }
}
