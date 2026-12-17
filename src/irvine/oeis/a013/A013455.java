package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013455 Expansion of e.g.f. sec(tan(x) - tanh(x)) (even-indexed coefficients only).
 * @author Sean A. Irvine
 */
public class A013455 extends EgfSequence {

  /** Construct the sequence. */
  public A013455() {
    super(0, 2, "sec((tan(x)-tanh(x)))");
  }
}
