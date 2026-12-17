package irvine.oeis.a349;

import irvine.oeis.gf.EgfSequence;

/**
 * A349429 Expansion of e.g.f. cos(5*x)*cos(9*x)/cos(15*x) (even powers only).
 * @author Georg Fischer
 */
public class A349429 extends EgfSequence {

  /** Construct the sequence. */
  public A349429() {
    super(0, 2, "cos(5*x)*cos(9*x)/cos(15*x)");
  }
}
