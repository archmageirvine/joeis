package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012148 Expansion of e.g.f. sec(tan(sin(x))), even powers only.
 * @author Sean A. Irvine
 */
public class A012148 extends EgfSequence {

  /** Construct the sequence. */
  public A012148() {
    super(0, 2, "sec(tan(sin(x)))");
  }
}
